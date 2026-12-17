package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.LineSegment: ImageVector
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
                moveTo(211.81f, 44.19f)
                arcToRelative(28f, 28f, 0f, false, false, -42.23f, 36.57f)
                lineTo(80.76f, 169.58f)
                arcToRelative(28f, 28f, 0f, false, false, -36.57f, 2.63f)
                horizontalLineToRelative(0f)
                arcToRelative(28f, 28f, 0f, true, false, 42.23f, 3f)
                lineToRelative(88.82f, -88.82f)
                arcToRelative(28f, 28f, 0f, false, false, 36.57f, -42.23f)
                close()
                moveToRelative(-133.67f, 162f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, -28.28f)
                arcTo(20f, 20f, 0f, false, true, 78.14f, 206.15f)
                close()
                moveToRelative(128f, -128f)
                arcToRelative(20f, 20f, 0f, false, true, -28.28f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(20f, 20f, 0f, true, true, 28.28f, 0f)
                close()
            }
        }.build()
        return _LineSegment!!
    }

@Suppress("ObjectPropertyName")
private var _LineSegment: ImageVector? = null
