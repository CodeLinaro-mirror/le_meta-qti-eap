inherit image

IMAGE_INSTALL += "packagegroup-telematics-qti"
IMAGE_INSTALL_append_cv2x += "packagegroup-telematics-cv2x-qti"

IMAGE_FEATURES = ""
IMAGE_FSTYPES = "tar.gz"

# Exclude unrelated packages from the image
# to reduce its size
PACKAGE_EXCLUDE += "libglib-2.0-locale-en-gb"
PACKAGE_EXCLUDE += "ncurses-terminfo-base"
PACKAGE_EXCLUDE += "rmc"
PACKAGE_EXCLUDE += "run-postinsts"
PACKAGE_EXCLUDE += "shared-mime-info"
