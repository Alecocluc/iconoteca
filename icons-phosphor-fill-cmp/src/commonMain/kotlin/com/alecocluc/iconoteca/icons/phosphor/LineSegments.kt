package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.LineSegments: ImageVector
    get() {
        if (_LineSegments != null) {
            return _LineSegments!!
        }
        _LineSegments = ImageVector.Builder(
            name = "LineSegments",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238.64f, 78.62f)
                arcTo(31.9f, 31.9f, 0f, false, true, 216f, 88f)
                arcToRelative(32.33f, 32.33f, 0f, false, true, -7.64f, -0.92f)
                lineToRelative(-26.63f, 49.46f)
                curveToRelative(0.3f, 0.28f, 0.6f, 0.56f, 0.89f, 0.85f)
                arcToRelative(32f, 32f, 0f, true, true, -50.2f, 6.38f)
                lineToRelative(-20.18f, -20.18f)
                arcTo(32f, 32f, 0f, false, true, 96f, 128f)
                arcToRelative(32.4f, 32.4f, 0f, false, true, -7.65f, -0.91f)
                lineTo(61.72f, 176.53f)
                curveToRelative(0.3f, 0.28f, 0.61f, 0.56f, 0.9f, 0.85f)
                arcToRelative(32f, 32f, 0f, true, true, -45.26f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(32f, 32f, 0f, false, true, 30.27f, -8.44f)
                lineToRelative(26.63f, -49.46f)
                curveToRelative(-0.3f, -0.28f, -0.6f, -0.56f, -0.89f, -0.85f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, -45.26f)
                horizontalLineToRelative(0f)
                arcToRelative(32f, 32f, 0f, false, true, 50.2f, 38.89f)
                lineToRelative(20.18f, 20.18f)
                arcToRelative(32.19f, 32.19f, 0f, false, true, 23.9f, -3.5f)
                lineToRelative(26.63f, -49.46f)
                curveToRelative(-0.3f, -0.28f, -0.61f, -0.56f, -0.9f, -0.85f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, -45.26f)
                horizontalLineToRelative(0f)
                arcToRelative(32f, 32f, 0f, false, true, 45.26f, 45.26f)
                close()
            }
        }.build()
        return _LineSegments!!
    }

@Suppress("ObjectPropertyName")
private var _LineSegments: ImageVector? = null
