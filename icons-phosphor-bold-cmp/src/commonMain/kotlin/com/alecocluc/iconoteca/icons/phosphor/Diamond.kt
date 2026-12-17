package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Diamond: ImageVector
    get() {
        if (_Diamond != null) {
            return _Diamond!!
        }
        _Diamond = ImageVector.Builder(
            name = "Diamond",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238.16f, 113.89f)
                lineTo(142.1f, 17.83f)
                arcToRelative(20f, 20f, 0f, false, false, -28.21f, 0f)
                lineToRelative(-96f, 96.06f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 28.22f)
                lineToRelative(96.05f, 96.06f)
                horizontalLineToRelative(0f)
                arcToRelative(20f, 20f, 0f, false, false, 28.21f, 0f)
                lineToRelative(96f, -96.06f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -28.22f)
                close()
                moveTo(128f, 218.33f)
                lineTo(37.68f, 128f)
                lineTo(128f, 37.67f)
                lineTo(218.32f, 128f)
                close()
            }
        }.build()
        return _Diamond!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond: ImageVector? = null
