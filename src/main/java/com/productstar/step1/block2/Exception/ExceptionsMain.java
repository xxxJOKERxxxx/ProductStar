package com.productstar.step1.block2.Exception;

public class ExceptionsMain {

    public static String name;

    public static void main(String[] args) throws AccessDeniedException {
        throw new AccessDeniedException("Пользователь A1 не имеет доступа к аккаунту 123");
    }


}
