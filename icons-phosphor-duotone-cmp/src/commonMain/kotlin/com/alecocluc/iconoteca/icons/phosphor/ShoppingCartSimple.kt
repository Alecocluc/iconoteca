package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ShoppingCartSimple: ImageVector
    get() {
        if (_ShoppingCartSimple != null) {
            return _ShoppingCartSimple!!
        }
        _ShoppingCartSimple = ImageVector.Builder(
            name = "ShoppingCartSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 72f)
                lineToRelative(-28.52f, 92.71f)
                arcTo(16f, 16f, 0f, false, true, 180.18f, 176f)
                horizontalLineTo(84.07f)
                arcToRelative(16f, 16f, 0f, false, true, -15.39f, -11.6f)
                lineTo(42.29f, 72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 216f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 96f, 216f)
                close()
                moveToRelative(88f, -16f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 184f, 200f)
                close()
                moveTo(231.65f, 74.35f)
                lineToRelative(-28.53f, 92.71f)
                arcTo(23.89f, 23.89f, 0f, false, true, 180.18f, 184f)
                horizontalLineTo(84.07f)
                arcTo(24.11f, 24.11f, 0f, false, true, 61f, 166.59f)
                lineTo(24.82f, 40f)
                horizontalLineTo(8f)
                arcTo(8f, 8f, 0f, false, true, 8f, 24f)
                horizontalLineTo(24.82f)
                arcTo(16.08f, 16.08f, 0f, false, true, 40.21f, 35.6f)
                lineTo(48.32f, 64f)
                horizontalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, true, 7.65f, 10.35f)
                close()
                moveTo(213.17f, 80f)
                horizontalLineTo(52.89f)
                lineToRelative(23.49f, 82.2f)
                arcToRelative(8f, 8f, 0f, false, false, 7.69f, 5.8f)
                horizontalLineToRelative(96.11f)
                arcToRelative(8f, 8f, 0f, false, false, 7.65f, -5.65f)
                close()
            }
        }.build()
        return _ShoppingCartSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ShoppingCartSimple: ImageVector? = null
