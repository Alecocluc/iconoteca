package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Storefront: ImageVector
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
                moveTo(28f, 112f)
                arcToRelative(36f, 36f, 0f, false, false, 16f, 29.92f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(141.92f)
                arcTo(36f, 36f, 0f, false, false, 228f, 112f)
                lineToRelative(0f, -16f)
                arcToRelative(4.09f, 4.09f, 0f, false, false, -0.13f, -1.1f)
                lineTo(213.5f, 44.7f)
                arcTo(12f, 12f, 0f, false, false, 202f, 36f)
                horizontalLineTo(54f)
                arcTo(12f, 12f, 0f, false, false, 42.5f, 44.7f)
                lineTo(28.15f, 94.9f)
                arcTo(4.09f, 4.09f, 0f, false, false, 28f, 96f)
                close()
                moveTo(50.19f, 46.9f)
                arcTo(4f, 4f, 0f, false, true, 54f, 44f)
                horizontalLineTo(202f)
                arcToRelative(4f, 4f, 0f, false, true, 3.84f, 2.9f)
                lineTo(218.7f, 92f)
                horizontalLineTo(37.3f)
                close()
                moveTo(100f, 100f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(12f)
                arcToRelative(28f, 28f, 0f, false, true, -56f, 0f)
                close()
                moveTo(36f, 112f)
                verticalLineTo(100f)
                horizontalLineTo(92f)
                verticalLineToRelative(12f)
                arcToRelative(28f, 28f, 0f, false, true, -56f, 0f)
                close()
                moveToRelative(168f, 96f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(145.94f)
                arcToRelative(36f, 36f, 0f, false, false, 44f, -17.48f)
                arcToRelative(36f, 36f, 0f, false, false, 64f, 0f)
                arcToRelative(36f, 36f, 0f, false, false, 44f, 17.48f)
                close()
                moveToRelative(-12f, -68f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, -28f)
                verticalLineTo(100f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(12f)
                arcTo(28f, 28f, 0f, false, true, 192f, 140f)
                close()
            }
        }.build()
        return _Storefront!!
    }

@Suppress("ObjectPropertyName")
private var _Storefront: ImageVector? = null
