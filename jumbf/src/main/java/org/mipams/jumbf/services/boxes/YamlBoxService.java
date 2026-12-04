package org.mipams.jumbf.services.boxes;

import org.springframework.stereotype.Service;

import org.mipams.jumbf.entities.YamlBox;
import org.mipams.jumbf.entities.ServiceMetadata;

@Service
public class YamlBoxService extends MemoryBoxService<YamlBox> {

    ServiceMetadata serviceMetadata = new ServiceMetadata(
            YamlBox.TYPE_ID,
            YamlBox.TYPE);

    @Override
    protected YamlBox initializeBox() {
        return new YamlBox();
    }

    @Override
    public ServiceMetadata getServiceMetadata() {
        return serviceMetadata;
    }
}