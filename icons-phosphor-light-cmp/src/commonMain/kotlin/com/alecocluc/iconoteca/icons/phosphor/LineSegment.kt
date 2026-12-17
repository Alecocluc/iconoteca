package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LineSegment: ImageVector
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
                moveTo(213.23f, 42.77f)
                arcTo(30f, 30f, 0f, false, false, 167f, 80.54f)
                lineTo(80.54f, 167f)
                arcToRelative(30.07f, 30.07f, 0f, false, false, -37.77f, 3.81f)
                horizontalLineToRelative(0f)
                arcTo(30f, 30f, 0f, true, false, 89f, 175.46f)
                lineTo(175.46f, 89f)
                arcToRelative(30f, 30f, 0f, false, false, 37.77f, -46.25f)
                close()
                moveToRelative(-136.51f, 162f)
                arcToRelative(18f, 18f, 0f, true, true, 0f, -25.46f)
                arcTo(18f, 18f, 0f, false, true, 76.72f, 204.74f)
                close()
                moveToRelative(128f, -128f)
                arcToRelative(18f, 18f, 0f, false, true, -25.46f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(18f, 18f, 0f, true, true, 25.46f, 0f)
                close()
            }
        }.build()
        return _LineSegment!!
    }

@Suppress("ObjectPropertyName")
private var _LineSegment: ImageVector? = null
