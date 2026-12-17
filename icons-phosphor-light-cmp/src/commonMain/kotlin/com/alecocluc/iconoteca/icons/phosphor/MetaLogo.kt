package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MetaLogo: ImageVector
    get() {
        if (_MetaLogo != null) {
            return _MetaLogo!!
        }
        _MetaLogo = ImageVector.Builder(
            name = "MetaLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238f, 149.31f)
                curveToRelative(0f, 15.75f, -3.07f, 29.17f, -8.88f, 38.81f)
                curveToRelative(-7.05f, 11.7f, -18f, 17.88f, -31.68f, 17.88f)
                curveToRelative(-26.74f, 0f, -46.3f, -36.51f, -67f, -75.17f)
                curveTo(113.14f, 98.57f, 93.55f, 62f, 74f, 62f)
                curveToRelative(-23.28f, 0f, -44f, 48.83f, -44f, 87.31f)
                curveToRelative(0f, 13.57f, 2.48f, 24.84f, 7.16f, 32.62f)
                curveToRelative(4.9f, 8.12f, 11.9f, 12.07f, 21.4f, 12.07f)
                curveToRelative(16.16f, 0f, 32.31f, -25.06f, 46f, -49.57f)
                arcTo(6f, 6f, 0f, false, true, 115f, 150.27f)
                curveTo(100f, 177.23f, 82f, 206f, 58.56f, 206f)
                curveToRelative(-13.67f, 0f, -24.63f, -6.18f, -31.68f, -17.88f)
                curveTo(21.07f, 178.48f, 18f, 165.06f, 18f, 149.31f)
                curveTo(18f, 108.82f, 39.81f, 50f, 74f, 50f)
                curveToRelative(26.74f, 0f, 46.3f, 36.51f, 67f, 75.17f)
                curveTo(158.29f, 157.43f, 177.88f, 194f, 197.44f, 194f)
                curveToRelative(9.5f, 0f, 16.5f, -3.95f, 21.4f, -12.07f)
                curveToRelative(4.68f, -7.78f, 7.16f, -19.05f, 7.16f, -32.62f)
                curveTo(226f, 110.83f, 205.29f, 62f, 182f, 62f)
                curveToRelative(-9f, 0f, -18.91f, 7.76f, -30.14f, 23.73f)
                arcToRelative(6f, 6f, 0f, false, true, -9.82f, -6.91f)
                curveTo(150.75f, 66.45f, 164.37f, 50f, 182f, 50f)
                curveTo(216.19f, 50f, 238f, 108.82f, 238f, 149.31f)
                close()
            }
        }.build()
        return _MetaLogo!!
    }

@Suppress("ObjectPropertyName")
private var _MetaLogo: ImageVector? = null
