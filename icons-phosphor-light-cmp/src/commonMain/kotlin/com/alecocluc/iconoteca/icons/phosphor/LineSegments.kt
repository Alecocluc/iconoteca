package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LineSegments: ImageVector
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
                moveTo(237.23f, 34.77f)
                arcToRelative(30.06f, 30.06f, 0f, false, false, -42.44f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(30.06f, 30.06f, 0f, false, false, 0f, 42.44f)
                curveToRelative(0.65f, 0.64f, 1.32f, 1.24f, 2f, 1.81f)
                lineToRelative(-28.14f, 52.26f)
                arcTo(30.11f, 30.11f, 0f, false, false, 143.46f, 135f)
                lineTo(121f, 112.54f)
                arcTo(30f, 30f, 0f, false, false, 74.78f, 74.78f)
                horizontalLineToRelative(0f)
                arcToRelative(30f, 30f, 0f, false, false, 0f, 42.43f)
                arcToRelative(26.28f, 26.28f, 0f, false, false, 2f, 1.82f)
                lineTo(48.64f, 171.29f)
                arcToRelative(30f, 30f, 0f, false, false, -29.87f, 7.5f)
                horizontalLineToRelative(0f)
                arcToRelative(30f, 30f, 0f, true, false, 42.44f, 0f)
                curveToRelative(-0.65f, -0.64f, -1.32f, -1.24f, -2f, -1.81f)
                lineToRelative(28.14f, -52.26f)
                arcTo(30.07f, 30.07f, 0f, false, false, 112.54f, 121f)
                lineTo(135f, 143.46f)
                arcToRelative(30f, 30f, 0f, true, false, 46.25f, -4.67f)
                arcToRelative(26.28f, 26.28f, 0f, false, false, -2f, -1.82f)
                lineToRelative(28.14f, -52.26f)
                arcToRelative(30f, 30f, 0f, false, false, 29.87f, -49.94f)
                close()
                moveToRelative(-184.51f, 178f)
                arcToRelative(18f, 18f, 0f, true, true, 0f, -25.46f)
                arcTo(18f, 18f, 0f, false, true, 52.72f, 212.74f)
                close()
                moveToRelative(30.55f, -104f)
                arcToRelative(18f, 18f, 0f, true, true, 25.46f, 0f)
                arcTo(18f, 18f, 0f, false, true, 83.27f, 108.73f)
                close()
                moveToRelative(89.46f, 64f)
                arcToRelative(18f, 18f, 0f, true, true, 0f, -25.46f)
                arcTo(18f, 18f, 0f, false, true, 172.73f, 172.73f)
                close()
                moveToRelative(56f, -104f)
                arcToRelative(18f, 18f, 0f, true, true, 0f, -25.46f)
                arcTo(18f, 18f, 0f, false, true, 228.74f, 68.72f)
                close()
            }
        }.build()
        return _LineSegments!!
    }

@Suppress("ObjectPropertyName")
private var _LineSegments: ImageVector? = null
