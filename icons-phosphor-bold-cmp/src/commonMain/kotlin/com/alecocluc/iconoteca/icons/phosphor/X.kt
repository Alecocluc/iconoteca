package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.X: ImageVector
    get() {
        if (_X != null) {
            return _X!!
        }
        _X = ImageVector.Builder(
            name = "X",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208.49f, 191.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(128f, 145f)
                lineTo(64.49f, 208.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(111f, 128f)
                lineTo(47.51f, 64.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(128f, 111f)
                lineToRelative(63.51f, -63.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(145f, 128f)
                close()
            }
        }.build()
        return _X!!
    }

@Suppress("ObjectPropertyName")
private var _X: ImageVector? = null
