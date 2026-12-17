package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Check: ImageVector
    get() {
        if (_Check != null) {
            return _Check!!
        }
        _Check = ImageVector.Builder(
            name = "Check",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.49f, 80.49f)
                lineToRelative(-128f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-56f, -56f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineTo(96f, 183f)
                lineTo(215.51f, 63.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                close()
            }
        }.build()
        return _Check!!
    }

@Suppress("ObjectPropertyName")
private var _Check: ImageVector? = null
