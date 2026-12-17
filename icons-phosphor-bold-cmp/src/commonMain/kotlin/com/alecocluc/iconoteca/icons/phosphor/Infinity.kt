package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Infinity: ImageVector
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
                moveTo(252f, 128f)
                arcToRelative(60f, 60f, 0f, false, true, -102.43f, 42.43f)
                lineToRelative(-0.49f, -0.53f)
                lineTo(89.22f, 102.31f)
                arcToRelative(36f, 36f, 0f, true, false, 0f, 51.38f)
                lineToRelative(3.08f, -3.48f)
                arcToRelative(12f, 12f, 0f, true, true, 18f, 15.91f)
                lineToRelative(-3.35f, 3.78f)
                lineToRelative(-0.49f, 0.53f)
                arcToRelative(60f, 60f, 0f, true, true, 0f, -84.86f)
                lineToRelative(0.49f, 0.53f)
                lineToRelative(59.86f, 67.59f)
                arcToRelative(36f, 36f, 0f, true, false, 0f, -51.38f)
                lineToRelative(-3.08f, 3.48f)
                arcToRelative(12f, 12f, 0f, true, true, -18f, -15.91f)
                lineToRelative(3.35f, -3.78f)
                lineToRelative(0.49f, -0.53f)
                arcTo(60f, 60f, 0f, false, true, 252f, 128f)
                close()
            }
        }.build()
        return _Infinity!!
    }

@Suppress("ObjectPropertyName")
private var _Infinity: ImageVector? = null
