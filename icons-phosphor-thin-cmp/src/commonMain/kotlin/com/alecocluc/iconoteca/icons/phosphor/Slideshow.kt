package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Slideshow: ImageVector
    get() {
        if (_Slideshow != null) {
            return _Slideshow!!
        }
        _Slideshow = ImageVector.Builder(
            name = "Slideshow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 52f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 52f, 64f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 192f, 52f)
                close()
                moveToRelative(4f, 140f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(236f, 56f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(28f, 56f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _Slideshow!!
    }

@Suppress("ObjectPropertyName")
private var _Slideshow: ImageVector? = null
