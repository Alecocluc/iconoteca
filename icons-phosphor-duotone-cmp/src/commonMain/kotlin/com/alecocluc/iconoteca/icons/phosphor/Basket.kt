package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Basket: ImageVector
    get() {
        if (_Basket != null) {
            return _Basket!!
        }
        _Basket = ImageVector.Builder(
            name = "Basket",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(231.93f, 97.06f)
                lineToRelative(-13.87f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, -7.93f, 6.94f)
                horizontalLineTo(45.87f)
                arcToRelative(8f, 8f, 0f, false, true, -7.93f, -6.94f)
                lineToRelative(-13.87f, -104f)
                arcTo(8f, 8f, 0f, false, true, 32f, 88f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 231.93f, 97.06f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 120f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(239.86f, 98.11f)
                lineTo(226f, 202.12f)
                arcTo(16f, 16f, 0f, false, true, 210.13f, 216f)
                horizontalLineTo(45.87f)
                arcTo(16f, 16f, 0f, false, true, 30f, 202.12f)
                lineToRelative(-13.87f, -104f)
                arcTo(16f, 16f, 0f, false, true, 32f, 80f)
                horizontalLineTo(68.37f)
                lineTo(122f, 18.73f)
                arcToRelative(8f, 8f, 0f, false, true, 12f, 0f)
                lineTo(187.63f, 80f)
                horizontalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, true, 15.85f, 18.11f)
                close()
                moveTo(89.63f, 80f)
                horizontalLineToRelative(76.74f)
                lineTo(128f, 36.15f)
                close()
                moveTo(224f, 96f)
                horizontalLineTo(32f)
                lineTo(45.87f, 200f)
                horizontalLineTo(210.13f)
                close()
                moveToRelative(-51.16f, 23.2f)
                lineToRelative(-5.6f, 56f)
                arcTo(8f, 8f, 0f, false, false, 174.4f, 184f)
                arcToRelative(7.44f, 7.44f, 0f, false, false, 0.81f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 7.95f, -7.2f)
                lineToRelative(5.6f, -56f)
                arcToRelative(8f, 8f, 0f, false, false, -15.92f, -1.6f)
                close()
                moveToRelative(-89.68f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -15.92f, 1.6f)
                lineToRelative(5.6f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 7.2f)
                arcToRelative(7.44f, 7.44f, 0f, false, false, 0.81f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 7.16f, -8.76f)
                close()
            }
        }.build()
        return _Basket!!
    }

@Suppress("ObjectPropertyName")
private var _Basket: ImageVector? = null
