package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CurrencyDollarSimple: ImageVector
    get() {
        if (_CurrencyDollarSimple != null) {
            return _CurrencyDollarSimple!!
        }
        _CurrencyDollarSimple = ImageVector.Builder(
            name = "CurrencyDollarSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198f, 168f)
                arcToRelative(46.06f, 46.06f, 0f, false, true, -46f, 46f)
                horizontalLineTo(134f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(214f)
                horizontalLineTo(104f)
                arcToRelative(46.06f, 46.06f, 0f, false, true, -46f, -46f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                arcToRelative(34f, 34f, 0f, false, false, 34f, 34f)
                horizontalLineToRelative(48f)
                arcToRelative(34f, 34f, 0f, false, false, 0f, -68f)
                horizontalLineTo(112f)
                arcToRelative(46f, 46f, 0f, false, true, 0f, -92f)
                horizontalLineToRelative(10f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(42f)
                horizontalLineToRelative(10f)
                arcToRelative(46.06f, 46.06f, 0f, false, true, 46f, 46f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcToRelative(34f, 34f, 0f, false, false, -34f, -34f)
                horizontalLineTo(112f)
                arcToRelative(34f, 34f, 0f, false, false, 0f, 68f)
                horizontalLineToRelative(40f)
                arcTo(46.06f, 46.06f, 0f, false, true, 198f, 168f)
                close()
            }
        }.build()
        return _CurrencyDollarSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyDollarSimple: ImageVector? = null
