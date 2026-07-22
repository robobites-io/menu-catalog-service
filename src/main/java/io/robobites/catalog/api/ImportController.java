package io.robobites.catalog.api;

import io.robobites.catalog.domain.MenuItem;
import io.robobites.catalog.service.XmlMenuImportService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/imports")
public class ImportController {
    private final XmlMenuImportService importService;

    public ImportController(XmlMenuImportService importService) {
        this.importService = importService;
    }

    @PostMapping(value = "/menus", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public List<MenuItem> importMenus(@RequestHeader("X-Robobites-Tenant") String tenantId,
                                      @RequestParam("file") MultipartFile file) throws Exception {
        return importService.importMenus(tenantId, file.getInputStream());
    }
}
