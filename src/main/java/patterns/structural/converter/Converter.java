package patterns.structural.converter;

public interface Converter<FROM, TO> {
    TO convert(FROM from);
}
