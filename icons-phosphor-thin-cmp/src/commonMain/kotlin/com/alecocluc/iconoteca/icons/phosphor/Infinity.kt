package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Infinity: ImageVector
    get() {
        if (_Infinity != null) {
            return _Infinity!!
        }
        _Infinity = ImageVector.Builder(
            name = "Infinity",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 128f)
                arcToRelative(52f, 52f, 0f, false, true, -88.77f, 36.77f)
                lineToRelative(-0.17f, -0.18f)
                lineTo(95f, 96.8f)
                arcToRelative(44f, 44f, 0f, true, false, 0f, 62.4f)
                lineToRelative(8.6f, -9.72f)
                arcToRelative(4f, 4f, 0f, false, true, 6f, 5.3f)
                lineToRelative(-8.68f, 9.81f)
                lineToRelative(-0.17f, 0.18f)
                arcToRelative(52f, 52f, 0f, true, true, 0f, -73.54f)
                lineToRelative(0.17f, 0.18f)
                lineToRelative(60f, 67.79f)
                arcToRelative(44f, 44f, 0f, true, false, 0f, -62.4f)
                lineToRelative(-8.6f, 9.72f)
                arcToRelative(4f, 4f, 0f, false, true, -6f, -5.3f)
                lineToRelative(8.68f, -9.81f)
                lineToRelative(0.17f, -0.18f)
                arcTo(52f, 52f, 0f, false, true, 244f, 128f)
                close()
            }
        }.build()
        return _Infinity!!
    }

@Suppress("ObjectPropertyName")
private var _Infinity: ImageVector? = null
