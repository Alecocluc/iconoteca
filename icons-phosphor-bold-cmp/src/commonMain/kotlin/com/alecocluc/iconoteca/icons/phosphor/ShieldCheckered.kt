package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ShieldCheckered: ImageVector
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
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 92.37f, 78.1f, 123f, 93.75f, 128.18f)
                arcToRelative(19.82f, 19.82f, 0f, false, false, 5.66f, 1f)
                curveToRelative(0.2f, 0f, 0.39f, 0f, 0.59f, 0f)
                reflectiveCurveToRelative(0.39f, 0f, 0.58f, 0f)
                arcToRelative(20f, 20f, 0f, false, false, 5.66f, -1f)
                curveTo(149.9f, 237.78f, 228f, 207.16f, 228f, 114.79f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 208f, 36f)
                close()
                moveToRelative(-4f, 78.79f)
                curveToRelative(0f, 0.41f, 0f, 0.81f, 0f, 1.21f)
                horizontalLineTo(140f)
                verticalLineTo(60f)
                horizontalLineToRelative(64f)
                close()
                moveTo(52f, 60f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(56f)
                horizontalLineTo(52f)
                curveToRelative(0f, -0.4f, 0f, -0.8f, 0f, -1.21f)
                close()
                moveToRelative(2.59f, 80f)
                horizontalLineTo(116f)
                verticalLineToRelative(74.72f)
                curveTo(96.33f, 205.21f, 63.92f, 183.37f, 54.59f, 140f)
                close()
                moveTo(140f, 214.72f)
                verticalLineTo(140f)
                horizontalLineToRelative(61.41f)
                curveTo(192.08f, 183.37f, 159.67f, 205.21f, 140f, 214.72f)
                close()
            }
        }.build()
        return _ShieldCheckered!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCheckered: ImageVector? = null
