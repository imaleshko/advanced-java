package org.maleshko.lab9.dao;

import org.maleshko.lab9.config.Config;
import org.maleshko.lab9.entity.Entry;

import java.util.List;

public class EntryDao {
    public Entry findById(Long id) {
        return Config.getSessionFactory().fromSession(session ->
                session.find(Entry.class, id));
    }

    public List<Entry> findByJournalId(Long journalId) {
        return Config.getSessionFactory().fromSession(session ->
                session.createSelectionQuery("from Entry e where e.journal.id = :journalId order by e.updatedAt desc", Entry.class)
                        .setParameter("journalId", journalId)
                        .getResultList());
    }


    public void create(Entry entry) {
        Config.getSessionFactory().inTransaction(session ->
                session.persist(entry));
    }

    public void update(Entry entry) {
        Config.getSessionFactory().inTransaction(session ->
                session.merge(entry));
    }

    public void deleteById(Long id) {
        Config.getSessionFactory().inTransaction(session -> {
            Entry entry = session.find(Entry.class, id);
            if (entry != null) {
                session.remove(entry);
            }
        });
    }
}
