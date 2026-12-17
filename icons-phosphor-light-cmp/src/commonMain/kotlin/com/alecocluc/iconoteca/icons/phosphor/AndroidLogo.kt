package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AndroidLogo: ImageVector
    get() {
        if (_AndroidLogo != null) {
            return _AndroidLogo!!
        }
        _AndroidLogo = ImageVector.Builder(
            name = "AndroidLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(174f, 156f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 174f, 156f)
                close()
                moveTo(92f, 146f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 92f, 146f)
                close()
                moveToRelative(146f, 22f)
                verticalLineToRelative(24f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(32f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(169.13f)
                arcTo(111.44f, 111.44f, 0f, false, true, 54.28f, 86.76f)
                lineTo(27.76f, 60.24f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, -8.48f)
                lineTo(63.61f, 79.12f)
                arcToRelative(108.59f, 108.59f, 0f, false, true, 64f, -21.12f)
                horizontalLineTo(128f)
                arcToRelative(109.17f, 109.17f, 0f, false, true, 64.58f, 20.93f)
                lineToRelative(27.18f, -27.17f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(201.93f, 86.55f)
                curveToRelative(1.26f, 1.15f, 2.5f, 2.32f, 3.72f, 3.53f)
                arcTo(109.29f, 109.29f, 0f, false, true, 238f, 168f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(98f, 98f, 0f, false, false, -98f, -98f)
                horizontalLineToRelative(-0.35f)
                curveTo(73.81f, 70.19f, 30f, 114.66f, 30f, 169.13f)
                verticalLineTo(192f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
            }
        }.build()
        return _AndroidLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidLogo: ImageVector? = null
