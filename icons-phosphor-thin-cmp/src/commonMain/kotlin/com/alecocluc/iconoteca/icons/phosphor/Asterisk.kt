package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Asterisk: ImageVector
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
                moveTo(211.43f, 178.06f)
                arcToRelative(4f, 4f, 0f, false, true, -5.49f, 1.37f)
                lineTo(132f, 135.06f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(135.06f)
                lineTo(50.06f, 179.43f)
                arcToRelative(4f, 4f, 0f, false, true, -4.12f, -6.86f)
                lineTo(120.22f, 128f)
                lineTo(45.94f, 83.43f)
                arcToRelative(4f, 4f, 0f, false, true, 4.12f, -6.86f)
                lineTo(124f, 120.94f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(80.94f)
                lineToRelative(73.94f, -44.37f)
                arcToRelative(4f, 4f, 0f, true, true, 4.12f, 6.86f)
                lineTo(135.78f, 128f)
                lineToRelative(74.28f, 44.57f)
                arcTo(4f, 4f, 0f, false, true, 211.43f, 178.06f)
                close()
            }
        }.build()
        return _Asterisk!!
    }

@Suppress("ObjectPropertyName")
private var _Asterisk: ImageVector? = null
