package edu.uhub.suma.backend.model;

import java.util.Objects;
import java.util.UUID;

abstract public class AbstractModel {
    private String uid;

    public String getUid() {
        if (uid == null || uid.isEmpty() ){
            uid = UUID.randomUUID().toString();
        }
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        AbstractModel that = (AbstractModel) o;
        return Objects.equals(getUid(), that.getUid());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getUid());
    }
}
