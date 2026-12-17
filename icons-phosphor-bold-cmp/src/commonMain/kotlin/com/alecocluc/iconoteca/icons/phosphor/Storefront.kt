package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Storefront: ImageVector
    get() {
        if (_Storefront != null) {
            return _Storefront!!
        }
        _Storefront = ImageVector.Builder(
            name = "Storefront",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 96f)
                arcToRelative(12f, 12f, 0f, false, false, -0.44f, -3.3f)
                lineTo(221.2f, 42.51f)
                arcTo(20.08f, 20.08f, 0f, false, false, 202f, 28f)
                horizontalLineTo(54f)
                arcTo(20.08f, 20.08f, 0f, false, false, 34.8f, 42.51f)
                lineTo(20.46f, 92.7f)
                arcTo(12f, 12f, 0f, false, false, 20f, 96f)
                lineToRelative(0f, 16f)
                arcToRelative(43.94f, 43.94f, 0f, false, false, 16f, 33.92f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(145.92f)
                arcTo(43.94f, 43.94f, 0f, false, false, 236f, 112f)
                close()
                moveToRelative(-24f, 16f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(40f)
                close()
                moveTo(44f, 112f)
                verticalLineToRelative(-4f)
                horizontalLineTo(84f)
                verticalLineToRelative(4f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                close()
                moveToRelative(64f, -4f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(4f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                close()
                moveTo(57.05f, 52f)
                horizontalLineTo(199f)
                lineToRelative(9.14f, 32f)
                horizontalLineTo(47.91f)
                close()
                moveTo(196f, 204f)
                horizontalLineTo(60f)
                verticalLineTo(155.81f)
                curveToRelative(1.32f, 0.12f, 2.65f, 0.19f, 4f, 0.19f)
                arcToRelative(43.86f, 43.86f, 0f, false, false, 32f, -13.85f)
                arcToRelative(43.89f, 43.89f, 0f, false, false, 64f, 0f)
                arcTo(43.86f, 43.86f, 0f, false, false, 192f, 156f)
                curveToRelative(1.35f, 0f, 2.68f, -0.07f, 4f, -0.19f)
                close()
            }
        }.build()
        return _Storefront!!
    }

@Suppress("ObjectPropertyName")
private var _Storefront: ImageVector? = null
