package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CurrencyNgn: ImageVector
    get() {
        if (_CurrencyNgn != null) {
            return _CurrencyNgn!!
        }
        _CurrencyNgn = ImageVector.Builder(
            name = "CurrencyNgn",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 112f)
                verticalLineToRelative(98f)
                lineToRelative(-51.51f, -66f)
                horizontalLineTo(64f)
                verticalLineTo(46f)
                lineToRelative(51.51f, 66f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 136f)
                horizontalLineTo(200f)
                verticalLineTo(120f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(200f)
                verticalLineTo(46f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(58f)
                horizontalLineTo(119.42f)
                lineTo(70.31f, 41.08f)
                arcTo(8f, 8f, 0f, false, false, 56f, 46f)
                verticalLineToRelative(58f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(56f)
                verticalLineToRelative(16f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(56f)
                verticalLineToRelative(58f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(152f)
                horizontalLineToRelative(64.58f)
                lineToRelative(49.11f, 62.92f)
                arcTo(8f, 8f, 0f, false, false, 192f, 218f)
                arcToRelative(7.8f, 7.8f, 0f, false, false, 2.6f, -0.44f)
                arcTo(8f, 8f, 0f, false, false, 200f, 210f)
                verticalLineTo(152f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-32f, -16f)
                verticalLineToRelative(16f)
                horizontalLineTo(144.39f)
                lineTo(131.9f, 120f)
                close()
                moveTo(72f, 69.25f)
                lineTo(99.12f, 104f)
                horizontalLineTo(72f)
                close()
                moveTo(72f, 136f)
                verticalLineTo(120f)
                horizontalLineToRelative(39.61f)
                lineToRelative(12.49f, 16f)
                close()
                moveToRelative(112f, 50.75f)
                lineTo(156.88f, 152f)
                horizontalLineTo(184f)
                close()
            }
        }.build()
        return _CurrencyNgn!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyNgn: ImageVector? = null
