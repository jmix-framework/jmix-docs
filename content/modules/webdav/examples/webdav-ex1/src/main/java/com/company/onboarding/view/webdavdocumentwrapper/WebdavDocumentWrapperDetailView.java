package com.company.onboarding.view.webdavdocumentwrapper;

import com.company.onboarding.entity.WebdavDocumentWrapper;

import com.company.onboarding.view.main.MainView;

import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.UiComponents;
import io.jmix.flowui.view.*;
import io.jmix.webdav.entity.WebdavDocument;
import io.jmix.webdav.entity.WebdavDocumentVersion;
import io.jmix.webdavflowui.component.WebdavDocumentUploadField;
import io.jmix.webdavflowui.component.WebdavDocumentVersionLink;
import org.springframework.beans.factory.annotation.Autowired;

@Route(value = "webdavDocumentWrappers/:id", layout = MainView.class)
@ViewController("WebdavDocumentWrapper.detail")
@ViewDescriptor("webdav-document-wrapper-detail-view.xml")
@EditedEntityContainer("webdavDocumentWrapperDc")
public class WebdavDocumentWrapperDetailView extends StandardDetailView<WebdavDocumentWrapper> {
    // tag::webdavDocumentField[]
    @ViewComponent
    private WebdavDocumentUploadField webdavDocumentField;

    // end::webdavDocumentField[]

    // tag::init[]
    @Subscribe
    public void onInit(final InitEvent event) {
        // end::init[]
        // tag::setMaxFileSize[]
        webdavDocumentField.setMaxFileSize(5242880);
        // end::setMaxFileSize[]
        // tag::init[]
    }
    // end::init[]

    @Autowired
    private UiComponents uiComponents;
    @ViewComponent
    private HorizontalLayout lastVersionBox;

    @Subscribe
    public void onReady(final ReadyEvent event) {
        WebdavDocument webdavDocument = getEditedEntity().getWebdavDocument();
        if (webdavDocument == null || webdavDocument.getLastVersion() == null) {
            return;
        }
        WebdavDocumentVersion documentVersion = webdavDocument.getLastVersion();
        // tag::version-link[]
        WebdavDocumentVersionLink webdavDocumentVersionLink =
                uiComponents.create(WebdavDocumentVersionLink.class);
        webdavDocumentVersionLink.setWebdavDocumentVersion(documentVersion);
        // end::version-link[]
        lastVersionBox.add(webdavDocumentVersionLink);
    }
}