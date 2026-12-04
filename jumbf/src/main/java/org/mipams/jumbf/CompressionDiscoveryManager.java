package org.mipams.jumbf;

import org.mipams.jumbf.util.MipamsException;
import org.mipams.jumbf.util.UnsupportedContentTypeException;
import org.mipams.jumbf.entities.BmffBox;
import org.mipams.jumbf.services.boxes.CompressionService;

import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CompressionDiscoveryManager {

    private static Logger logger = Logger.getLogger(CompressionDiscoveryManager.class.getName());

    @Autowired
    protected List<CompressionService<? extends BmffBox>> compressionServiceList;

    public CompressionService<? extends BmffBox> getCompressionServiceBasedOnContentBoxType(int contentBoxTypeId)
            throws MipamsException {

        for (CompressionService<? extends BmffBox> service : compressionServiceList) {

            final int serviceSupportedBoxTypeId = service.getServiceMetadata().getBoxTypeId();

            logger.log(Level.FINE, Integer.toString(serviceSupportedBoxTypeId));

            if (serviceSupportedBoxTypeId == contentBoxTypeId) {
                return service;
            }
        }

        throw new UnsupportedContentTypeException(
                String.format("Box with uuid %d is not a Content Box used for compression", contentBoxTypeId));
    }
}