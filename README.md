# ![Astertom](images/Astertom-logo-300-71.jpg)

## meta-astertom

Yocto layer for building Astertom distribution for reference boards.

## Supported boards

- raspberrypi4-64

## Dependencies

This layer depends on additional layers:

- [bitbake](https://git.openembedded.org/bitbake) (branch `2.18`)
- [openembedded-core](https://git.openembedded.org/openembedded-core)
- [meta-yocto](https://git.yoctoproject.org/meta-yocto)
- [meta-openembedded](https://git.openembedded.org/meta-openembedded)

Optional:

- [meta-raspberrypi](https://git.yoctoproject.org/meta-raspberrypi)

Supported Yocto Project release: 6.0 LTS (`wrynose`). All layers except `bitbake` use the `wrynose` branch. The exact commits are pinned in [kas/layers.yml](kas/layers.yml).

## Environment preparation

### General information

Before starting building, make sure that all required tools are installed on your host machine. For more informations how to configure your machine visit [Yocto project page documentation](https://docs.yoctoproject.org/index.html)

### Using [kas](https://kas.readthedocs.io/en/latest/intro.html)

Clone required layers

```bash
kas checkout meta-astertom/kas-rpi.yml
```

Build `astertom-core-image`

```bash
kas build meta-astertom/kas-rpi.yml
```

### Manual

According to yocto manual:

- Clone all required repositories inside the same directory
- Clone meta-astertom layer inside the same directory
- Create build directory
- Configure `bblayers.conf` file with proper paths
- Configure `local.conf` file according to your need and set `DISTRO = "astertom"`
- Configuration fragments from the `kas` directory of this layer can be used as examples

## Building image and sdk

Source environment script

```bash
source [path_to_cloned_layers]/openembedded-core/oe-init-build-env [path_to_build_directory]
```

Building default image

```bash
bitbake astertom-core-image
```

Building sdk

```bash
bitbake astertom-core-image -c populate_sdk
```

```Note: All output files are located in default locations inside build directory```

## Additional informations

- `astertom-dev-image` allows `root` to log in without a password. It is meant for development only. `astertom-core-image` does not enable this.
