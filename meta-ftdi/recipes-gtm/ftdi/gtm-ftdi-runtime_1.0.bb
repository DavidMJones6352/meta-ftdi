SUMMARY = "GTM FTDI runtime deps (scoped to meta-ftdi)"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

# Only what your runtime scripts need
RDEPENDS:${PN} = "python3-core python3-pyserial"

# No files installed; this is a pure dependency carrier
ALLOW_EMPTY:${PN} = "1"
