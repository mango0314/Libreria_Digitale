package it.unirc.pwm.biblioteca.util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

	private static final Logger LOGGER =
			LogManager.getLogger(HibernateUtil.class);

	private static final SessionFactory sessionFactory =
			buildSessionFactory();

	private HibernateUtil() {
	}

	private static SessionFactory buildSessionFactory() {
		try {
			return new Configuration()
					.configure(
							"it/unirc/pwm/biblioteca/cfg/hibernate.cfg.xml"
							)
					.buildSessionFactory();

		} catch (Throwable ex) {
			LOGGER.error("Creazione della SessionFactory fallita", ex);
			throw new ExceptionInInitializerError(ex);
		}
	}

	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}

	public static void close() {
		sessionFactory.close();
	}
}