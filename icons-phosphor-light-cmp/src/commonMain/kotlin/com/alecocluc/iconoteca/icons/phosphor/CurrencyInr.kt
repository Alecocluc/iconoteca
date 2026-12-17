package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CurrencyInr: ImageVector
    get() {
        if (_CurrencyInr != null) {
            return _CurrencyInr!!
        }
        _CurrencyInr = ImageVector.Builder(
            name = "CurrencyInr",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(206f, 80f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(165.69f)
                arcToRelative(59.36f, 59.36f, 0f, false, true, 0.31f, 6f)
                arcToRelative(58.07f, 58.07f, 0f, false, true, -58f, 58f)
                horizontalLineTo(87.52f)
                lineTo(164f, 219.56f)
                arcToRelative(6f, 6f, 0f, false, true, -8.08f, 8.88f)
                lineToRelative(-88f, -80f)
                arcTo(6f, 6f, 0f, false, true, 72f, 138f)
                horizontalLineToRelative(36f)
                arcToRelative(46.06f, 46.06f, 0f, false, false, 46f, -46f)
                arcToRelative(47.61f, 47.61f, 0f, false, false, -0.4f, -6f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(78.33f)
                arcTo(46.08f, 46.08f, 0f, false, false, 108f, 46f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(143.27f)
                arcToRelative(58.25f, 58.25f, 0f, false, true, 19.86f, 28f)
                horizontalLineTo(200f)
                arcTo(6f, 6f, 0f, false, true, 206f, 80f)
                close()
            }
        }.build()
        return _CurrencyInr!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyInr: ImageVector? = null
