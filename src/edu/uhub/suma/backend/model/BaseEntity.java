package edu.uhub.suma.backend.model;

abstract public class BaseEntity extends AbstractModel{
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


}
