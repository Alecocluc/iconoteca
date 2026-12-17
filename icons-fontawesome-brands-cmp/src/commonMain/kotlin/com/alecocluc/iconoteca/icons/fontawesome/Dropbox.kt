package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Dropbox: ImageVector
    get() {
        if (_Dropbox != null) {
            return _Dropbox!!
        }
        _Dropbox = ImageVector.Builder(
            name = "Dropbox",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288.4f, 116.3f)
                lineToRelative(-132f, 84.3f)
                lineToRelative(132f, 84.3f)
                lineToRelative(-132f, 84.3f)
                lineToRelative(-132.4f, -85.1f)
                lineToRelative(132.3f, -84.3f)
                lineToRelative(-132.3f, -83.5f)
                lineToRelative(132.3f, -84.3f)
                lineToRelative(132.1f, 84.3f)
                close()
                moveTo(155.6f, 395.7f)
                lineToRelative(132f, -84.3f)
                lineToRelative(132f, 84.3f)
                lineToRelative(-132f, 84.3f)
                lineToRelative(-132f, -84.3f)
                close()
                moveTo(288.4f, 284.1f)
                lineToRelative(132f, -84.3f)
                lineToRelative(-132f, -83.6f)
                lineToRelative(131.3f, -84.2f)
                lineToRelative(132.3f, 84.3f)
                lineToRelative(-132.3f, 84.3f)
                lineToRelative(132.3f, 84.2f)
                lineToRelative(-132.3f, 84.3f)
                lineToRelative(-131.3f, -85f)
                close()
            }
        }.build()
        return _Dropbox!!
    }

@Suppress("ObjectPropertyName")
private var _Dropbox: ImageVector? = null
