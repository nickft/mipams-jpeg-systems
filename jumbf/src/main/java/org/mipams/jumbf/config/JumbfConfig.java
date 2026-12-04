package org.mipams.jumbf.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.mipams.jumbf.BmffBoxServiceDiscoveryManager;
import org.mipams.jumbf.CompressionDiscoveryManager;
import org.mipams.jumbf.ContentTypeDiscoveryManager;
import org.mipams.jumbf.services.CoreGeneratorService;
import org.mipams.jumbf.services.CoreParserService;
import org.mipams.jumbf.services.Jp2CodestreamGenerator;
import org.mipams.jumbf.services.Jp2CodestreamParser;
import org.mipams.jumbf.services.JpegCodestreamGenerator;
import org.mipams.jumbf.services.JpegCodestreamParser;
import org.mipams.jumbf.services.JpegXLGenerator;
import org.mipams.jumbf.services.JpegXLParser;
import org.mipams.jumbf.services.boxes.BinaryDataBoxService;
import org.mipams.jumbf.services.boxes.BrobBoxService;
import org.mipams.jumbf.services.boxes.CborBoxService;
import org.mipams.jumbf.services.boxes.ContiguousCodestreamBoxService;
import org.mipams.jumbf.services.boxes.DescriptionBoxService;
import org.mipams.jumbf.services.boxes.EmbeddedFileDescriptionBoxService;
import org.mipams.jumbf.services.boxes.JsonBoxService;
import org.mipams.jumbf.services.boxes.JumbfBoxService;
import org.mipams.jumbf.services.boxes.PaddingBoxService;
import org.mipams.jumbf.services.boxes.PrivateBoxService;
import org.mipams.jumbf.services.boxes.UuidBoxService;
import org.mipams.jumbf.services.boxes.XmlBoxService;
import org.mipams.jumbf.services.boxes.YamlBoxService;
import org.mipams.jumbf.services.content_types.CborContentType;
import org.mipams.jumbf.services.content_types.ContiguousCodestreamContentType;
import org.mipams.jumbf.services.content_types.EmbeddedFileContentType;
import org.mipams.jumbf.services.content_types.JsonContentType;
import org.mipams.jumbf.services.content_types.UuidContentType;
import org.mipams.jumbf.services.content_types.XmlContentType;
import org.mipams.jumbf.services.content_types.YamlContentType;

@Configuration
public class JumbfConfig {

    @Bean
    public CoreParserService coreParserService() {
        return new CoreParserService();
    }

    @Bean
    public CoreGeneratorService coreGeneratorService() {
        return new CoreGeneratorService();
    }

    @Bean
    public ContentTypeDiscoveryManager contentTypeDiscoveryManager() {
        return new ContentTypeDiscoveryManager();
    }

    @Bean
    public JsonBoxService jsonBoxService() {
        return new JsonBoxService();
    }

    @Bean
    public JsonContentType jsonContentType() {
        return new JsonContentType();
    }

    @Bean
    public XmlBoxService xmlBoxService() {
        return new XmlBoxService();
    }

    @Bean
    public XmlContentType xmlContentType() {
        return new XmlContentType();
    }

    @Bean
    public UuidBoxService uuidBoxService() {
        return new UuidBoxService();
    }

    @Bean
    public YamlBoxService yamlBoxService() {
        return new YamlBoxService();
    }

    @Bean
    public BrobBoxService brobBoxService() {
        return new BrobBoxService();
    }

    @Bean
    public UuidContentType uuidContentType() {
        return new UuidContentType();
    }

    @Bean
    public CborBoxService cborBoxService() {
        return new CborBoxService();
    }

    @Bean
    public CborContentType cborContentType() {
        return new CborContentType();
    }

    @Bean
    public ContiguousCodestreamBoxService contiguousCodestreamBoxService() {
        return new ContiguousCodestreamBoxService();
    }

    @Bean
    public ContiguousCodestreamContentType contiguousCodestreamContentType() {
        return new ContiguousCodestreamContentType();
    }

    @Bean
    public EmbeddedFileDescriptionBoxService embeddedFileDescriptionBoxService() {
        return new EmbeddedFileDescriptionBoxService();
    }

    @Bean
    public BinaryDataBoxService binaryDataBoxService() {
        return new BinaryDataBoxService();
    }

    @Bean
    public EmbeddedFileContentType embeddedFileContentType() {
        return new EmbeddedFileContentType();
    }

    @Bean
    public YamlContentType yamlContenTypeService() {
        return new YamlContentType();
    }

    @Bean
    public DescriptionBoxService descriptionBoxService() {
        return new DescriptionBoxService();
    }

    @Bean
    public JumbfBoxService jumbfBoxService() {
        return new JumbfBoxService();
    }

    @Bean
    public PaddingBoxService paddingBoxService() {
        return new PaddingBoxService();
    }

    @Bean
    public JpegXLParser jpegXLParser() {
        return new JpegXLParser();
    }

    @Bean
    public JpegXLGenerator jpegXLGenerator() {
        return new JpegXLGenerator();
    }

    @Bean
    public JpegCodestreamParser jpegCodestreamParser() {
        return new JpegCodestreamParser();
    }

    @Bean
    public JpegCodestreamGenerator jpegCodestreamGenerator() {
        return new JpegCodestreamGenerator();
    }

    @Bean
    public Jp2CodestreamGenerator jp2CodestreamGenerator() {
        return new Jp2CodestreamGenerator();
    }

    @Bean
    public Jp2CodestreamParser jp2CodestreamParser() {
        return new Jp2CodestreamParser();
    }

    @Bean
    public BmffBoxServiceDiscoveryManager bmffBoxServiceDiscoveryManager() {
        return new BmffBoxServiceDiscoveryManager();
    }

    @Bean
    public CompressionDiscoveryManager compressionDiscoveryManager() {
        return new CompressionDiscoveryManager();
    }

    @Bean
    public PrivateBoxService privateBoxService() {
        return new PrivateBoxService();
    }
}
