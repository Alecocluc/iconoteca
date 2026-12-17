package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AmazonLogo: ImageVector
    get() {
        if (_AmazonLogo != null) {
            return _AmazonLogo!!
        }
        _AmazonLogo = ImageVector.Builder(
            name = "AmazonLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 168f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(182.48f)
                lineToRelative(-5.66f, 5.66f)
                curveTo(225.6f, 191.15f, 188.86f, 230f, 128f, 230f)
                curveToRelative(-62f, 0f, -98.92f, -40.27f, -100.46f, -42f)
                arcToRelative(6f, 6f, 0f, true, true, 8.92f, -8f)
                curveToRelative(0.34f, 0.37f, 35.09f, 38f, 91.54f, 38f)
                reflectiveCurveToRelative(91.2f, -37.64f, 91.55f, -38f)
                lineToRelative(0.21f, -0.22f)
                lineToRelative(5.76f, -5.76f)
                horizontalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, true, 246f, 168f)
                close()
                moveTo(162f, 99.56f)
                verticalLineTo(84f)
                arcTo(38f, 38f, 0f, false, false, 90.14f, 66.73f)
                arcToRelative(6f, 6f, 0f, true, true, -10.68f, -5.46f)
                arcTo(50f, 50f, 0f, false, true, 174f, 84f)
                verticalLineToRelative(92f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(164.44f)
                arcToRelative(50f, 50f, 0f, true, true, 0f, -64.88f)
                close()
                moveTo(162f, 132f)
                arcToRelative(38f, 38f, 0f, true, false, -38f, 38f)
                arcTo(38f, 38f, 0f, false, false, 162f, 132f)
                close()
            }
        }.build()
        return _AmazonLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AmazonLogo: ImageVector? = null
