package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Slideshow: ImageVector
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
                moveTo(184f, 44f)
                horizontalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 52f, 64f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 184f, 44f)
                close()
                moveToRelative(-4f, 144f)
                horizontalLineTo(76f)
                verticalLineTo(68f)
                horizontalLineTo(180f)
                close()
                moveTo(244f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(36f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _Slideshow!!
    }

@Suppress("ObjectPropertyName")
private var _Slideshow: ImageVector? = null
