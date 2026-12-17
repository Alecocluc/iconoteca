package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ShieldCheckered: ImageVector
    get() {
        if (_ShieldCheckered != null) {
            return _ShieldCheckered!!
        }
        _ShieldCheckered = ImageVector.Builder(
            name = "ShieldCheckered",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(215.39f, 128f)
                curveToRelative(-7f, 73.93f, -71.47f, 99.12f, -84.93f, 103.59f)
                arcTo(7.93f, 7.93f, 0f, false, true, 128f, 232f)
                verticalLineTo(128f)
                horizontalLineToRelative(87.39f)
                close()
                moveTo(128f, 48f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(58.77f)
                quadToRelative(0f, 6.85f, 0.61f, 13.21f)
                horizontalLineTo(128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 40f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 89.62f, 75.82f, 119.34f, 91f, 124.38f)
                arcToRelative(15.44f, 15.44f, 0f, false, false, 10f, 0f)
                curveToRelative(15.2f, -5.05f, 91f, -34.77f, 91f, -124.39f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 208f, 40f)
                close()
                moveToRelative(0f, 74.79f)
                curveToRelative(0f, 1.77f, 0f, 3.5f, -0.11f, 5.21f)
                horizontalLineTo(136f)
                verticalLineTo(56f)
                horizontalLineToRelative(72f)
                close()
                moveTo(48f, 56f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(64f)
                horizontalLineTo(48.11f)
                curveToRelative(-0.07f, -1.71f, -0.11f, -3.44f, -0.11f, -5.21f)
                close()
                moveToRelative(1.74f, 80f)
                horizontalLineTo(120f)
                verticalLineToRelative(84.92f)
                curveTo(100.32f, 212.56f, 58.73f, 188.92f, 49.74f, 136f)
                close()
                moveTo(136f, 220.91f)
                verticalLineTo(136f)
                horizontalLineToRelative(70.26f)
                curveTo(197.27f, 188.89f, 155.72f, 212.54f, 136f, 220.91f)
                close()
            }
        }.build()
        return _ShieldCheckered!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCheckered: ImageVector? = null
