package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Flickr: ImageVector
    get() {
        if (_Flickr != null) {
            return _Flickr!!
        }
        _Flickr = ImageVector.Builder(
            name = "Flickr",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 32f)
                lineTo(48f, 32f)
                curveTo(21.5f, 32f, 0f, 53.5f, 0f, 80f)
                lineTo(0f, 432f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(352f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -352f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                close()
                moveTo(144.5f, 192f)
                arcToRelative(63.5f, 63.5f, 0f, true, true, 0f, 127f)
                arcToRelative(63.5f, 63.5f, 0f, true, true, 0f, -127f)
                close()
                moveToRelative(159f, 0f)
                arcToRelative(63.5f, 63.5f, 0f, true, true, 0f, 127f)
                arcToRelative(63.5f, 63.5f, 0f, true, true, 0f, -127f)
                close()
            }
        }.build()
        return _Flickr!!
    }

@Suppress("ObjectPropertyName")
private var _Flickr: ImageVector? = null
