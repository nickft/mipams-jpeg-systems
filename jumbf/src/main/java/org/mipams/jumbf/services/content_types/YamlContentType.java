package org.mipams.jumbf.services.content_types;

import java.io.OutputStream;
import java.io.InputStream;
import java.util.List;

import org.mipams.jumbf.entities.BmffBox;
import org.mipams.jumbf.entities.YamlBox;
import org.mipams.jumbf.entities.ParseMetadata;
import org.mipams.jumbf.services.boxes.YamlBoxService;
import org.mipams.jumbf.util.MipamsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class YamlContentType implements ContentTypeService {

    @Autowired
    YamlBoxService yamlBoxService;

    @Override
    public String getContentTypeUuid() {
        return "79616D6C-0011-0010-8000-00AA00389B71";
    }

    @Override
    public List<BmffBox> parseContentBoxesFromJumbfFile(InputStream input, ParseMetadata parseMetadata)
            throws MipamsException {
        YamlBox yamlBox = yamlBoxService.parseFromJumbfFile(input, parseMetadata);
        return List.of(yamlBox);
    }

    @Override
    public void writeContentBoxesToJumbfFile(List<BmffBox> inputBox, OutputStream outputStream)
            throws MipamsException {
        YamlBox YamlBox = (YamlBox) inputBox.get(0);
        yamlBoxService.writeToJumbfFile(YamlBox, outputStream);
    }

}