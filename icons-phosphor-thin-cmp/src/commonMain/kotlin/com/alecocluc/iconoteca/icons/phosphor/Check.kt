package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Check: ImageVector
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
                moveTo(226.83f, 74.83f)
                lineToRelative(-128f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-56f, -56f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(96f, 194.34f)
                lineTo(221.17f, 69.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                close()
            }
        }.build()
        return _Check!!
    }

@Suppress("ObjectPropertyName")
private var _Check: ImageVector? = null
