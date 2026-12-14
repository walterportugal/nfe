package com.fincatto.documentofiscal.nfe400.classes.nota;

import com.fincatto.documentofiscal.utils.DFPersister;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

public class NFNotaInfoItemImpostoIBSCBSTIBSGDevTribTest {

    @Test
    public void deveLerGrupoSemPDevTrib() throws Exception {
        // pDevTrib e opcional no XSD (minOccurs="0"); XML autorizado antes da criacao do campo nao o possui
        final String xml = "<gDevTrib><vDevTrib>0.00</vDevTrib></gDevTrib>";
        final NFNotaInfoItemImpostoIBSCBSTIBS.GDevTrib devTrib = new DFPersister().read(NFNotaInfoItemImpostoIBSCBSTIBS.GDevTrib.class, xml);

        Assertions.assertNull(devTrib.getpDevTrib());
        Assertions.assertEquals("0.00", devTrib.getVDevTrib());
    }

    @Test
    public void deveLerGrupoComPDevTrib() throws Exception {
        final String xml = "<gDevTrib><pDevTrib>20.00</pDevTrib><vDevTrib>1.50</vDevTrib></gDevTrib>";
        final NFNotaInfoItemImpostoIBSCBSTIBS.GDevTrib devTrib = new DFPersister().read(NFNotaInfoItemImpostoIBSCBSTIBS.GDevTrib.class, xml);

        Assertions.assertEquals("20.00", devTrib.getpDevTrib());
        Assertions.assertEquals("1.50", devTrib.getVDevTrib());
    }

    @Test
    public void deveGerarXMLSemPDevTribQuandoNaoInformado() {
        final NFNotaInfoItemImpostoIBSCBSTIBS.GDevTrib devTrib = new NFNotaInfoItemImpostoIBSCBSTIBS.GDevTrib();
        devTrib.setVDevTrib(new BigDecimal("0.00"));

        // gerado isolado, a raiz sai com o nome da classe; dentro do item sai como gDevTrib
        final String xml = devTrib.toString();
        Assertions.assertFalse(xml.contains("pDevTrib"));
        Assertions.assertTrue(xml.contains("><vDevTrib>0.00</vDevTrib></"));
    }

    @Test
    public void deveGerarXMLComPDevTribQuandoInformado() {
        final NFNotaInfoItemImpostoIBSCBSTIBS.GDevTrib devTrib = new NFNotaInfoItemImpostoIBSCBSTIBS.GDevTrib();
        devTrib.setpDevTrib(new BigDecimal("20"));
        devTrib.setVDevTrib(new BigDecimal("1.50"));

        Assertions.assertTrue(devTrib.toString().contains("><pDevTrib>20.00</pDevTrib><vDevTrib>1.50</vDevTrib></"));
    }
}
