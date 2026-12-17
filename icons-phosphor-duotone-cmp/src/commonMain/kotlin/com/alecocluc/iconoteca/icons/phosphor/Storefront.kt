package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Storefront: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 96f)
                verticalLineToRelative(16f)
                arcToRelative(32f, 32f, 0f, false, true, -64f, 0f)
                verticalLineTo(96f)
                horizontalLineTo(96f)
                verticalLineToRelative(16f)
                arcToRelative(32f, 32f, 0f, false, true, -64f, 0f)
                verticalLineTo(96f)
                lineTo(46.34f, 45.8f)
                arcTo(8f, 8f, 0f, false, true, 54f, 40f)
                horizontalLineTo(202f)
                arcToRelative(8f, 8f, 0f, false, true, 7.69f, 5.8f)
                close()
            }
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
                verticalLineToRelative(16f)
                arcToRelative(40f, 40f, 0f, false, false, 16f, 32f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(144f)
                arcToRelative(40f, 40f, 0f, false, false, 16f, -32f)
                close()
                moveTo(54f, 48f)
                horizontalLineTo(202f)
                lineToRelative(11.42f, 40f)
                horizontalLineTo(42.61f)
                close()
                moveToRelative(50f, 56f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(8f)
                arcToRelative(24f, 24f, 0f, false, true, -48f, 0f)
                close()
                moveToRelative(-16f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(24f, 24f, 0f, false, true, -48f, 0f)
                verticalLineToRelative(-8f)
                close()
                moveTo(200f, 208f)
                horizontalLineTo(56f)
                verticalLineTo(151.2f)
                arcToRelative(40.57f, 40.57f, 0f, false, false, 8f, 0.8f)
                arcToRelative(40f, 40f, 0f, false, false, 32f, -16f)
                arcToRelative(40f, 40f, 0f, false, false, 64f, 0f)
                arcToRelative(40f, 40f, 0f, false, false, 32f, 16f)
                arcToRelative(40.57f, 40.57f, 0f, false, false, 8f, -0.8f)
                close()
                moveToRelative(-8f, -72f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(8f)
                arcTo(24f, 24f, 0f, false, true, 192f, 136f)
                close()
            }
        }.build()
        return _Storefront!!
    }

@Suppress("ObjectPropertyName")
private var _Storefront: ImageVector? = null
