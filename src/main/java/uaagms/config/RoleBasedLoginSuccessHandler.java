
package uaagms.config;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RoleBasedLoginSuccessHandler
    implements AuthenticationSuccessHandler {

  @Override
  public void onAuthenticationSuccess(
      HttpServletRequest request,
      HttpServletResponse response,
      Authentication authentication)
      throws IOException, ServletException {

    for (GrantedAuthority authority : authentication.getAuthorities()) {

      String role = authority.getAuthority();

      switch (role) {
        case "ROLE_ADMIN":
          response.sendRedirect("/admin/dashboard.html");
          return;

        case "ROLE_REVIEWER":
          response.sendRedirect("/reviewer/dashboard.html");
          return;

        case "ROLE_STUDENT":
          response.sendRedirect("/dashboard.html");
          return;
      }
    }

    response.sendRedirect("/");
  }
}
