package net.wzz.forever_love_sword.util;

import io.netty.util.internal.shaded.org.jctools.util.UnsafeAccess;
import sun.misc.Unsafe;

import java.lang.reflect.Field;

public class UnsafeUtil {
    public static void replaceClass(Object o, Class<?> tc) {
        if (o == null)
            throw new NullPointerException("object == null");
        if (tc == null)
            throw new NullPointerException("targetClass == null");
        //UnsafeAccess.UNSAFE.ensureClassInitialized(tc);
        try {
            int klass_ptr = UnsafeAccess.UNSAFE.getIntVolatile(UnsafeAccess.UNSAFE.allocateInstance(tc), 8L);
            UnsafeAccess.UNSAFE.putIntVolatile(o, 8L, klass_ptr);
        } catch (InstantiationException ex) {
            throw new RuntimeException(ex);
        }
    }

    public static final sun.misc.Unsafe unsafe;

    static {
        try {
            sun.misc.Unsafe found = null;
            Field[] arr$ = sun.misc.Unsafe.class.getDeclaredFields();
            for (Field field : arr$) {
                if (field.getType() == Unsafe.class) {
                    field.setAccessible(true);
                    found = (Unsafe) field.get(null);
                    break;
                }
            }
            if (found == null) {
                throw new IllegalStateException("Can't find instance of sun.misc.Unsafe");
            } else {
                unsafe = found;
            }
        } catch (Throwable var5) {
            throw new ExceptionInInitializerError(var5);
        }
    }
    private static Object newInstance(Class<?> clazz) {
        try {
            return unsafe.allocateInstance(clazz);
        } catch (InstantiationException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void redefineObjectClass(Object object, Class<?> clazz) {
        int address;
        address = unsafe.getIntVolatile(newInstance(clazz), 8L);
        unsafe.putIntVolatile(object, 8L, address);
    }
}
