package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Storefront: ImageVector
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
                moveTo(232f, 96f)
                arcToRelative(7.89f, 7.89f, 0f, false, false, -0.3f, -2.2f)
                lineTo(217.35f, 43.6f)
                arcTo(16.07f, 16.07f, 0f, false, false, 202f, 32f)
                horizontalLineTo(54f)
                arcTo(16.07f, 16.07f, 0f, false, false, 38.65f, 43.6f)
                lineTo(24.31f, 93.8f)
                arcTo(7.89f, 7.89f, 0f, false, false, 24f, 96f)
                horizontalLineToRelative(0f)
                verticalLineToRelative(16f)
                arcToRelative(40f, 40f, 0f, false, false, 16f, 32f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(144f)
                arcToRelative(40f, 40f, 0f, false, false, 16f, -32f)
                verticalLineTo(96f)
                close()
                moveTo(88f, 112f)
                arcToRelative(24f, 24f, 0f, false, true, -35.12f, 21.26f)
                arcToRelative(7.88f, 7.88f, 0f, false, false, -1.82f, -1.06f)
                arcTo(24f, 24f, 0f, false, true, 40f, 112f)
                verticalLineToRelative(-8f)
                horizontalLineTo(88f)
                close()
                moveToRelative(64f, 0f)
                arcToRelative(24f, 24f, 0f, false, true, -48f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(48f)
                close()
                moveToRelative(64f, 0f)
                arcToRelative(24f, 24f, 0f, false, true, -11.07f, 20.2f)
                arcToRelative(8.08f, 8.08f, 0f, false, false, -1.8f, 1.05f)
                arcTo(24f, 24f, 0f, false, true, 168f, 112f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(48f)
                close()
            }
        }.build()
        return _Storefront!!
    }

@Suppress("ObjectPropertyName")
private var _Storefront: ImageVector? = null
