package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Rewind: ImageVector
    get() {
        if (_Rewind != null) {
            return _Rewind!!
        }
        _Rewind = ImageVector.Builder(
            name = "Rewind",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(225.7f, 54.46f)
                arcToRelative(20f, 20f, 0f, false, false, -20.33f, 0.66f)
                lineTo(132f, 101.85f)
                verticalLineToRelative(-30f)
                arcToRelative(19.91f, 19.91f, 0f, false, false, -30.63f, -16.72f)
                lineTo(13.19f, 111.29f)
                arcToRelative(19.79f, 19.79f, 0f, false, false, 0f, 33.42f)
                lineToRelative(88.18f, 56.17f)
                arcTo(19.91f, 19.91f, 0f, false, false, 132f, 184.16f)
                verticalLineToRelative(-30f)
                lineToRelative(73.37f, 46.73f)
                arcTo(19.91f, 19.91f, 0f, false, false, 236f, 184.16f)
                verticalLineTo(71.84f)
                arcTo(19.84f, 19.84f, 0f, false, false, 225.7f, 54.46f)
                close()
                moveTo(108f, 176.64f)
                lineTo(31.63f, 128f)
                lineTo(108f, 79.36f)
                close()
                moveToRelative(104f, 0f)
                lineTo(135.63f, 128f)
                lineTo(212f, 79.36f)
                close()
            }
        }.build()
        return _Rewind!!
    }

@Suppress("ObjectPropertyName")
private var _Rewind: ImageVector? = null
