package com.example.demo1;

class FileSystem {
    private final Directory root = new Directory("", null);
    private Directory current = root;

    public void mkdir(String path) {
        Directory dir = resolveParent(path);
        String name = getName(path);
        if (dir.get(name) == null) {
            dir.add(new Directory(name, dir));
        }
    }

    public void touch(String path) {
        Directory dir = resolveParent(path);
        String name = getName(path);
        if (dir.get(name) == null) {
            dir.add(new FileNode(name, dir));
        }
    }

    public void ls() {
        for (Node node : current.list()) {
            System.out.println(node.getName());
        }
    }

    public void cd(String path) {
        Directory target = resolveDir(path);
        if (target != null) {
            current = target;
        } else {
            System.out.println("No such directory");
        }
    }

    public void pwd() {
        System.out.println(current.getPath());
    }

    public void rm(String path) {
        Directory dir = resolveParent(path);
        String name = getName(path);
        if (!dir.remove(name)) {
            System.out.println("No such file or directory");
        }
    }

    // ---------- Helpers -------------

    private Directory resolveDir(String path) {
        String[] parts = path.split("/");
        Directory dir = path.startsWith("/") ? root : current;

        for (String part : parts) {
            if (part.isEmpty() || part.equals(".")) continue;
            if (part.equals("..")) {
                if (dir.parent != null) dir = dir.parent;
            } else {
                Node node = dir.get(part);
                if (!(node instanceof Directory)) return null;
                dir = (Directory) node;
            }
        }
        return dir;
    }

    private Directory resolveParent(String path) {
        int lastSlash = path.lastIndexOf('/');
        String parentPath = (lastSlash == -1) ? "." : path.substring(0, lastSlash);
        return resolveDir(parentPath);
    }

    private String getName(String path) {
        int lastSlash = path.lastIndexOf('/');
        return (lastSlash == -1) ? path : path.substring(lastSlash + 1);
    }
}

