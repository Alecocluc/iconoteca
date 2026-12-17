package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.LineSegments: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(57f, 183f)
                arcTo(24f, 24f, 0f, true, true, 23f, 183f)
                arcTo(24f, 24f, 0f, false, true, 57f, 183f)
                close()
                moveTo(79f, 79f)
                arcTo(24f, 24f, 0f, true, false, 113f, 79f)
                arcTo(24f, 24f, 0f, false, false, 79f, 79f)
                close()
                moveToRelative(64f, 64f)
                arcTo(24f, 24f, 0f, true, false, 177f, 143f)
                arcTo(24f, 24f, 0f, false, false, 143f, 143f)
                close()
                moveTo(233f, 39f)
                arcTo(24f, 24f, 0f, true, false, 233f, 73f)
                arcTo(24f, 24f, 0f, false, false, 233f, 39f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238.64f, 33.36f)
                arcToRelative(32f, 32f, 0f, false, false, -45.26f, 0f)
                horizontalLineToRelative(0f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, 45.26f)
                curveToRelative(0.29f, 0.29f, 0.6f, 0.57f, 0.9f, 0.85f)
                lineToRelative(-26.63f, 49.46f)
                arcToRelative(32.19f, 32.19f, 0f, false, false, -23.9f, 3.5f)
                lineToRelative(-20.18f, -20.18f)
                arcToRelative(32f, 32f, 0f, false, false, -50.2f, -38.89f)
                horizontalLineToRelative(0f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, 45.26f)
                curveToRelative(0.29f, 0.29f, 0.59f, 0.57f, 0.89f, 0.85f)
                lineTo(47.63f, 168.94f)
                arcToRelative(32f, 32f, 0f, false, false, -30.27f, 8.44f)
                horizontalLineToRelative(0f)
                arcToRelative(32f, 32f, 0f, true, false, 45.26f, 0f)
                curveToRelative(-0.29f, -0.29f, -0.6f, -0.57f, -0.9f, -0.85f)
                lineToRelative(26.63f, -49.46f)
                arcTo(32.4f, 32.4f, 0f, false, false, 96f, 128f)
                arcToRelative(32f, 32f, 0f, false, false, 16.25f, -4.41f)
                lineToRelative(20.18f, 20.18f)
                arcToRelative(32f, 32f, 0f, true, false, 50.2f, -6.38f)
                curveToRelative(-0.29f, -0.29f, -0.59f, -0.57f, -0.89f, -0.85f)
                lineToRelative(26.63f, -49.46f)
                arcTo(32.33f, 32.33f, 0f, false, false, 216f, 88f)
                arcToRelative(32f, 32f, 0f, false, false, 22.63f, -54.62f)
                close()
                moveTo(51.3f, 211.33f)
                arcToRelative(16f, 16f, 0f, false, true, -22.63f, -22.64f)
                horizontalLineToRelative(0f)
                arcTo(16f, 16f, 0f, true, true, 51.3f, 211.33f)
                close()
                moveToRelative(33.38f, -104f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -22.63f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, true, true, 0f, 22.63f)
                close()
                moveToRelative(86.64f, 64f)
                arcToRelative(16f, 16f, 0f, false, true, -22.63f, -22.63f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, false, true, 22.63f, 22.63f)
                close()
                moveToRelative(56f, -104f)
                arcTo(16f, 16f, 0f, true, true, 204.7f, 44.67f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, false, true, 22.63f, 22.64f)
                close()
            }
        }.build()
        return _LineSegments!!
    }

@Suppress("ObjectPropertyName")
private var _LineSegments: ImageVector? = null
