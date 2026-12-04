package org.mipams.jumbf.services.boxes;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.mipams.jumbf.entities.BmffBox;
import org.mipams.jumbf.entities.JumbfBox;
import org.mipams.jumbf.entities.PaddingBox;
import org.mipams.jumbf.entities.ParseMetadata;
import org.mipams.jumbf.entities.ServiceMetadata;
import org.mipams.jumbf.services.content_types.ContentTypeService;
import org.mipams.jumbf.CompressionDiscoveryManager;
import org.mipams.jumbf.ContentTypeDiscoveryManager;
import org.mipams.jumbf.util.CoreUtils;
import org.mipams.jumbf.util.MipamsException;
import org.mipams.jumbf.util.UnsupportedContentTypeException;

@Service
public final class JumbfBoxService extends BmffBoxService<JumbfBox> {

    private static final Logger logger = Logger.getLogger(JumbfBoxService.class.getName());

    @Autowired
    DescriptionBoxService descriptionBoxService;

    @Autowired
    ContentTypeDiscoveryManager contentTypeDiscoveryManager;

    @Autowired
    CompressionDiscoveryManager compressionDiscoveryManager;

    @Autowired
    PaddingBoxService paddingBoxService;

    ServiceMetadata serviceMetadata = new ServiceMetadata(JumbfBox.TYPE_ID,
            JumbfBox.TYPE);

    @Override
    protected JumbfBox initializeBox() {
        return new JumbfBox();
    }

    @Override
    public ServiceMetadata getServiceMetadata() {
        return serviceMetadata;
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Override
    protected void writeBmffPayloadToJumbfFile(JumbfBox jumbfBox, OutputStream outputStream)
            throws MipamsException {

        String contentTypeUuid = jumbfBox.getDescriptionBox().getUuid();

        ContentTypeService contentTypeService = contentTypeDiscoveryManager
                .getContentBoxServiceBasedOnContentUuid(contentTypeUuid);

        descriptionBoxService.writeToJumbfFile(jumbfBox.getDescriptionBox(), outputStream);

        if (jumbfBox.getDescriptionBox().isCompressed()) {
            CompressionService compressionService = compressionDiscoveryManager
                    .getCompressionServiceBasedOnContentBoxType(jumbfBox.getContentBoxList().get(0).getTypeId());

            compressionService.writeToJumbfFile(jumbfBox.getContentBoxList().get(0), outputStream);
        } else {
            contentTypeService.writeContentBoxesToJumbfFile(jumbfBox.getContentBoxList(), outputStream);
        }

        if (jumbfBox.getPaddingBox() != null) {
            paddingBoxService.writeToJumbfFile(jumbfBox.getPaddingBox(), outputStream);
        }

    }

    @Override
    protected void populatePayloadFromJumbfFile(JumbfBox jumbfBox, ParseMetadata parseMetadata, InputStream input)
            throws MipamsException {

        final long nominalPayloadSize = jumbfBox.getPayloadSizeFromBmffHeaders();

        ParseMetadata descriptionParseMetadata = new ParseMetadata();
        descriptionParseMetadata.setAvailableBytesForBox(nominalPayloadSize);
        descriptionParseMetadata.setParentDirectory(parseMetadata.getParentDirectory());

        jumbfBox.setDescriptionBox(descriptionBoxService.parseFromJumbfFile(input, descriptionParseMetadata));

        long actualSize = jumbfBox.getDescriptionBox().getBoxSizeFromBmffHeaders();

        String contentTypeUuid = jumbfBox.getDescriptionBox().getUuid();

        long actualPayloadSize = nominalPayloadSize != 0 ? nominalPayloadSize - actualSize : 0;

        ContentTypeService contentTypeService = null;
        try {

            try {
                contentTypeService = contentTypeDiscoveryManager
                        .getContentBoxServiceBasedOnContentUuid(contentTypeUuid);
            } catch (UnsupportedContentTypeException e) {
                CoreUtils.skipBytesFromInputStream(input, actualPayloadSize);
                throw new UnsupportedContentTypeException(e);
            }

            ParseMetadata contentParseMetadata = new ParseMetadata();
            contentParseMetadata.setAvailableBytesForBox(actualPayloadSize);
            contentParseMetadata.setParentDirectory(parseMetadata.getParentDirectory());

            List<BmffBox> contentBoxList = new ArrayList<>();

            if (jumbfBox.getDescriptionBox().isCompressed()) {
                int currentTypeId = CoreUtils.getNextBoxType(input);

                CompressionService<? extends BmffBox> compressionService = compressionDiscoveryManager
                        .getCompressionServiceBasedOnContentBoxType(currentTypeId);

                BmffBox contentBox = (BmffBox) compressionService.parseFromJumbfFile(input, contentParseMetadata);

                contentBoxList.add(contentBox);
            } else {
                contentBoxList = contentTypeService.parseContentBoxesFromJumbfFile(input,
                        contentParseMetadata);
            }

            jumbfBox.setContentBoxList(contentBoxList);

            actualSize += jumbfBox.calculateContentBoxListSize(contentBoxList);

            if (nominalPayloadSize > 0 && nominalPayloadSize - actualSize == 0) {
                return;
            }

            Long remainingBytes = nominalPayloadSize != 0 ? nominalPayloadSize - actualSize : 0;

            if (input.available() > 0 && CoreUtils.isPaddingBoxNext(input)) {

                ParseMetadata paddingParseMetadata = new ParseMetadata();
                paddingParseMetadata.setAvailableBytesForBox(remainingBytes);
                paddingParseMetadata.setParentDirectory(parseMetadata.getParentDirectory());

                PaddingBox paddingBox = paddingBoxService.parseFromJumbfFile(input, paddingParseMetadata);
                jumbfBox.setPaddingBox(paddingBox);
            }
        } catch (IOException e) {
            throw new MipamsException(e);
        }

        logger.log(Level.FINE, "Discovered box: " + jumbfBox.toString());
    }

    public JumbfBox parseSuperBox(InputStream input, ParseMetadata parseMetadata) throws MipamsException {
        return super.parseFromJumbfFile(input, parseMetadata);
    }
}