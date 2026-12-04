package org.mipams.jumbf.services.boxes;

import org.mipams.jumbf.entities.BrobBox;
import org.mipams.jumbf.entities.ServiceMetadata;

public class BrobBoxService extends FileBoxService<BrobBox> implements CompressionService<BrobBox> {

    ServiceMetadata serviceMetadata = new ServiceMetadata(BrobBox.TYPE_ID,
            BrobBox.TYPE);

    @Override
    protected BrobBox initializeBox() {
        return new BrobBox();
    }

    @Override
    public ServiceMetadata getServiceMetadata() {
        return serviceMetadata;
    }

    @Override
    protected String getExtension() {
        return "brob";
    }
}