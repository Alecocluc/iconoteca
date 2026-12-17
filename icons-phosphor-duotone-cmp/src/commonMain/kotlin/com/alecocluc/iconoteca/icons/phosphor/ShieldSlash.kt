package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ShieldSlash: ImageVector
    get() {
        if (_ShieldSlash != null) {
            return _ShieldSlash!!
        }
        _ShieldSlash = ImageVector.Builder(
            name = "ShieldSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 84.18f, -71.31f, 112.07f, -85.54f, 116.8f)
                arcToRelative(7.54f, 7.54f, 0f, false, true, -4.92f, 0f)
                curveTo(111.31f, 226.86f, 40f, 199f, 40f, 114.79f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(53.92f, 34.62f)
                arcTo(8f, 8f, 0f, false, false, 40.26f, 42f)
                arcTo(16f, 16f, 0f, false, false, 32f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 89.62f, 75.82f, 119.34f, 91f, 124.38f)
                arcToRelative(15.44f, 15.44f, 0f, false, false, 10f, 0f)
                arcToRelative(147.19f, 147.19f, 0f, false, false, 54.59f, -33.76f)
                lineToRelative(14.51f, 16f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.77f)
                close()
                moveTo(128f, 224f)
                curveToRelative(-13.53f, -4.5f, -80f, -30.68f, -80f, -109.18f)
                verticalLineTo(56f)
                horizontalLineToRelative(3.73f)
                lineTo(176.8f, 193.57f)
                arcTo(130.13f, 130.13f, 0f, false, true, 128f, 224f)
                close()
                moveTo(224f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 19.67f, -3.73f, 37.93f, -11.1f, 54.29f)
                arcToRelative(8f, 8f, 0f, true, true, -14.59f, -6.57f)
                curveToRelative(6.43f, -14.28f, 9.69f, -30.33f, 9.69f, -47.72f)
                verticalLineTo(56f)
                lineTo(98.52f, 56f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, -16f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 56f)
                close()
            }
        }.build()
        return _ShieldSlash!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldSlash: ImageVector? = null
