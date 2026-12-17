package es.caib.interdoc.ejb.facade;

import es.caib.interdoc.commons.utils.Constants;

import javax.annotation.security.RolesAllowed;
import javax.annotation.security.RunAs;
import javax.ejb.Stateless;

/**
 * EJB d'utilitat per pemetre executar mètodes amb permisos
 */
@Stateless
@RunAs(Constants.ITD_ADMIN)
@RolesAllowed({ Constants.ITD_WS, Constants.ITD_USER, Constants.ITD_ADMIN })
public class AdminManager {

    public void exec(Runnable runnable) {
        runnable.run();
    }
}