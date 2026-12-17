package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AmazonLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 132f)
                arcToRelative(44f, 44f, 0f, true, true, -44f, -44f)
                arcTo(44f, 44f, 0f, false, true, 168f, 132f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 168f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(187.31f)
                lineToRelative(-2.21f, 2.22f)
                curveTo(226.69f, 192.9f, 189.44f, 232f, 128f, 232f)
                curveToRelative(-62.84f, 0f, -100.38f, -40.91f, -101.95f, -42.65f)
                arcTo(8f, 8f, 0f, false, true, 38f, 178.65f)
                curveTo(38.27f, 179f, 72.5f, 216f, 128f, 216f)
                reflectiveCurveToRelative(89.73f, -37f, 90.07f, -37.36f)
                arcToRelative(3.85f, 3.85f, 0f, false, true, 0.27f, -0.3f)
                lineToRelative(2.35f, -2.34f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 248f, 168f)
                close()
                moveTo(160f, 94.53f)
                verticalLineTo(84f)
                arcTo(36f, 36f, 0f, false, false, 91.92f, 67.64f)
                arcToRelative(8f, 8f, 0f, false, true, -14.25f, -7.28f)
                arcTo(52f, 52f, 0f, false, true, 176f, 84f)
                verticalLineToRelative(92f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineToRelative(-6.53f)
                arcToRelative(52f, 52f, 0f, true, true, 0f, -74.94f)
                close()
                moveTo(160f, 132f)
                arcToRelative(36f, 36f, 0f, true, false, -36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 160f, 132f)
                close()
            }
        }.build()
        return _AmazonLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AmazonLogo: ImageVector? = null
