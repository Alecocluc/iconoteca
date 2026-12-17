package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FastForward: ImageVector
    get() {
        if (_FastForward != null) {
            return _FastForward!!
        }
        _FastForward = ImageVector.Builder(
            name = "FastForward",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 128f)
                arcToRelative(15.76f, 15.76f, 0f, false, true, -7.33f, 13.34f)
                lineTo(152.48f, 197.5f)
                arcTo(15.91f, 15.91f, 0f, false, true, 128f, 184.16f)
                verticalLineToRelative(-37.3f)
                lineTo(48.48f, 197.5f)
                arcTo(15.91f, 15.91f, 0f, false, true, 24f, 184.16f)
                verticalLineTo(71.84f)
                arcTo(15.91f, 15.91f, 0f, false, true, 48.48f, 58.5f)
                lineTo(128f, 109.14f)
                verticalLineTo(71.84f)
                arcTo(15.91f, 15.91f, 0f, false, true, 152.48f, 58.5f)
                lineToRelative(88.19f, 56.16f)
                arcTo(15.76f, 15.76f, 0f, false, true, 248f, 128f)
                close()
            }
        }.build()
        return _FastForward!!
    }

@Suppress("ObjectPropertyName")
private var _FastForward: ImageVector? = null
