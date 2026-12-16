package org.maleshko.lab9.dao;

import org.maleshko.lab9.config.Config;
import org.maleshko.lab9.entity.Journal;

import java.util.List;

public class JournalDao {
    public Journal findById(Long id) {
        return Config.getSessionFactory().fromSession(session ->
                session.find(Journal.class, id));
    }

    public List<Journal> findAll() {
        return Config.getSessionFactory().fromSession(session ->
                session.createSelectionQuery("from Journal order by updatedAt desc", Journal.class).getResultList());
    }

    public void create(Journal journal) {
        Config.getSessionFactory().inTransaction(session ->
                session.persist(journal));
    }

    public void update(Journal journal) {
        Config.getSessionFactory().inTransaction(session ->
                session.merge(journal));
    }

    public void deleteById(Long id) {
        Config.getSessionFactory().inTransaction(session -> {
            Journal journal = session.find(Journal.class, id);
            if (journal != null) {
                session.remove(journal);
            }
        });
    }
}
