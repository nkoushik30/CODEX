package handbook.runtime;

import java.io.IOException;
import java.io.InputStream;

public final class LoaderProbe {
    private static final String NAME = "handbook.runtime.plugins.PluginMarker";
    private static final String RESOURCE = "/handbook/runtime/plugins/PluginMarker.class";

    private LoaderProbe() {
    }

    public static void main(String[] args) throws ClassNotFoundException {
        ClassLoader parent = LoaderProbe.class.getClassLoader();
        ClassLoader isolatedLoader = new IsolatedMarkerLoader(parent);
        Class<?> parentType = Class.forName(NAME, false, parent);
        Class<?> childType = Class.forName(NAME, false, isolatedLoader);
        System.out.println("same binary name: " + parentType.getName().equals(childType.getName()));
        System.out.println("same type: " + (parentType == childType));
        System.out.println("isolated loader owns child: " + (childType.getClassLoader() == isolatedLoader));
        System.out.println("request child initialization");
        Class.forName(NAME, true, isolatedLoader);
        Class.forName(NAME, true, isolatedLoader);
    }

    private static final class IsolatedMarkerLoader extends ClassLoader {
        IsolatedMarkerLoader(ClassLoader parent) {
            super(parent);
        }

        @Override
        protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
            if (!NAME.equals(name)) {
                return super.loadClass(name, resolve);
            }
            synchronized (getClassLoadingLock(name)) {
                Class<?> type = findLoadedClass(name);
                if (type == null) {
                    type = findClass(name);
                }
                if (resolve) {
                    resolveClass(type);
                }
                return type;
            }
        }

        @Override
        protected Class<?> findClass(String name) throws ClassNotFoundException {
            if (!NAME.equals(name)) {
                throw new ClassNotFoundException(name);
            }
            try (InputStream bytes = LoaderProbe.class.getResourceAsStream(RESOURCE)) {
                if (bytes == null) {
                    throw new ClassNotFoundException(name + ": missing bundled class resource");
                }
                byte[] data = bytes.readAllBytes();
                return defineClass(name, data, 0, data.length);
            } catch (IOException failure) {
                throw new ClassNotFoundException(name, failure);
            }
        }
    }
}
