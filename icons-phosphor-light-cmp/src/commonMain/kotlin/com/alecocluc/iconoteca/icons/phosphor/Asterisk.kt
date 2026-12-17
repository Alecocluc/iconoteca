package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Asterisk: ImageVector
    get() {
        if (_Asterisk != null) {
            return _Asterisk!!
        }
        _Asterisk = ImageVector.Builder(
            name = "Asterisk",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.14f, 179.09f)
                arcToRelative(6f, 6f, 0f, false, true, -8.23f, 2.06f)
                lineTo(134f, 138.6f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(138.6f)
                lineTo(51.09f, 181.15f)
                arcTo(6.07f, 6.07f, 0f, false, true, 48f, 182f)
                arcToRelative(6f, 6f, 0f, false, true, -3.1f, -11.15f)
                lineTo(116.34f, 128f)
                lineTo(44.91f, 85.15f)
                arcToRelative(6f, 6f, 0f, false, true, 6.18f, -10.3f)
                lineTo(122f, 117.4f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(77.4f)
                lineToRelative(70.91f, -42.55f)
                arcToRelative(6f, 6f, 0f, false, true, 6.18f, 10.3f)
                lineTo(139.66f, 128f)
                lineToRelative(71.43f, 42.85f)
                arcTo(6f, 6f, 0f, false, true, 213.14f, 179.09f)
                close()
            }
        }.build()
        return _Asterisk!!
    }

@Suppress("ObjectPropertyName")
private var _Asterisk: ImageVector? = null
