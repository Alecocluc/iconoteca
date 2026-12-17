package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Lightning: ImageVector
    get() {
        if (_Lightning != null) {
            return _Lightning!!
        }
        _Lightning = ImageVector.Builder(
            name = "Lightning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.85f, 125.46f)
                lineToRelative(-112f, 120f)
                arcToRelative(8f, 8f, 0f, false, true, -13.69f, -7f)
                lineToRelative(14.66f, -73.33f)
                lineTo(45.19f, 143.49f)
                arcToRelative(8f, 8f, 0f, false, true, -3f, -13f)
                lineToRelative(112f, -120f)
                arcToRelative(8f, 8f, 0f, false, true, 13.69f, 7f)
                lineTo(153.18f, 90.9f)
                lineToRelative(57.63f, 21.61f)
                arcToRelative(8f, 8f, 0f, false, true, 3f, 12.95f)
                close()
            }
        }.build()
        return _Lightning!!
    }

@Suppress("ObjectPropertyName")
private var _Lightning: ImageVector? = null
