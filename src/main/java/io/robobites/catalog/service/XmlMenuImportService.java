package io.robobites.catalog.service;

import io.robobites.catalog.domain.MenuItem;
import io.robobites.catalog.repo.MenuItemRepository;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class XmlMenuImportService {
    private final MenuItemRepository itemRepository;

    public XmlMenuImportService(MenuItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public List<MenuItem> importMenus(String tenantId, InputStream inputStream) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(new InputSource(inputStream));
        NodeList nodes = document.getElementsByTagName("item");
        List<MenuItem> items = new ArrayList<>();
        for (int i = 0; i < nodes.getLength(); i++) {
            Element element = (Element) nodes.item(i);
            MenuItem item = new MenuItem();
            item.setTenantId(tenantId);
            item.setKitchenId(text(element, "kitchenId"));
            item.setName(text(element, "name"));
            item.setCategory(text(element, "category"));
            item.setBasePriceCents(Integer.parseInt(text(element, "basePriceCents")));
            item.setActive(Boolean.parseBoolean(text(element, "active")));
            item.setApproved(false);
            item.setOwnerTeam("catalog-imports");
            items.add(itemRepository.save(item));
        }
        return items;
    }

    private String text(Element element, String tag) {
        return element.getElementsByTagName(tag).item(0).getTextContent();
    }
}
