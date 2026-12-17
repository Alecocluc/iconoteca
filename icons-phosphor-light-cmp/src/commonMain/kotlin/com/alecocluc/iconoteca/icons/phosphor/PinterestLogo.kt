package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PinterestLogo: ImageVector
    get() {
        if (_PinterestLogo != null) {
            return _PinterestLogo!!
        }
        _PinterestLogo = ImageVector.Builder(
            name = "PinterestLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214f, 112f)
                curveToRelative(0f, 22.05f, -7.7f, 42.19f, -21.68f, 56.73f)
                curveTo(179.32f, 182.25f, 161.71f, 190f, 144f, 190f)
                curveToRelative(-19.42f, 0f, -31.55f, -7.07f, -38.63f, -13.64f)
                lineToRelative(-11.53f, 49f)
                arcTo(6f, 6f, 0f, false, true, 88f, 230f)
                arcToRelative(5.89f, 5.89f, 0f, false, true, -1.37f, -0.16f)
                arcToRelative(6f, 6f, 0f, false, true, -4.47f, -7.21f)
                lineToRelative(32f, -136f)
                arcToRelative(6f, 6f, 0f, true, true, 11.68f, 2.74f)
                lineTo(108.75f, 162f)
                curveToRelative(2.8f, 4.33f, 12.46f, 16f, 35.25f, 16f)
                curveToRelative(28.51f, 0f, 58f, -24.69f, 58f, -66f)
                arcTo(74f, 74f, 0f, true, false, 63.9f, 149f)
                arcToRelative(6f, 6f, 0f, true, true, -10.39f, 6f)
                arcTo(86f, 86f, 0f, true, true, 214f, 112f)
                close()
            }
        }.build()
        return _PinterestLogo!!
    }

@Suppress("ObjectPropertyName")
private var _PinterestLogo: ImageVector? = null
