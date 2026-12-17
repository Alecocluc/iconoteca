package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Flickr: ImageVector
    get() {
        if (_Flickr != null) {
            return _Flickr!!
        }
        _Flickr = ImageVector.Builder(
            name = "Flickr",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.334f, 6.666f)
                curveTo(2.3884f, 6.666f, 0f, 9.055f, 0f, 12f)
                curveToRelative(0f, 2.9456f, 2.3884f, 5.334f, 5.334f, 5.334f)
                curveToRelative(2.9456f, 0f, 5.332f, -2.3884f, 5.332f, -5.334f)
                curveToRelative(0f, -2.945f, -2.3864f, -5.334f, -5.332f, -5.334f)
                close()
                moveToRelative(13.332f, 0f)
                curveToRelative(-2.9456f, 0f, -5.332f, 2.389f, -5.332f, 5.334f)
                curveToRelative(0f, 2.9456f, 2.3864f, 5.334f, 5.332f, 5.334f)
                curveTo(21.6116f, 17.334f, 24f, 14.9456f, 24f, 12f)
                curveToRelative(0f, -2.945f, -2.3884f, -5.334f, -5.334f, -5.334f)
                close()
            }
        }.build()
        return _Flickr!!
    }

@Suppress("ObjectPropertyName")
private var _Flickr: ImageVector? = null
