package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.LineSegment: ImageVector
    get() {
        if (_LineSegment != null) {
            return _LineSegment!!
        }
        _LineSegment = ImageVector.Builder(
            name = "LineSegment",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214.64f, 86.62f)
                arcToRelative(32.07f, 32.07f, 0f, false, true, -38.89f, 4.94f)
                lineTo(91.56f, 175.75f)
                arcToRelative(32f, 32f, 0f, true, true, -50.2f, -6.37f)
                horizontalLineToRelative(0f)
                arcToRelative(32.06f, 32.06f, 0f, false, true, 38.89f, -4.94f)
                lineToRelative(84.19f, -84.19f)
                arcToRelative(32f, 32f, 0f, true, true, 50.2f, 6.37f)
                close()
            }
        }.build()
        return _LineSegment!!
    }

@Suppress("ObjectPropertyName")
private var _LineSegment: ImageVector? = null
