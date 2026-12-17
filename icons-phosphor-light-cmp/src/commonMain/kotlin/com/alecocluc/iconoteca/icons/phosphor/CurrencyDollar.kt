package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CurrencyDollar: ImageVector
    get() {
        if (_CurrencyDollar != null) {
            return _CurrencyDollar!!
        }
        _CurrencyDollar = ImageVector.Builder(
            name = "CurrencyDollar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 122f)
                horizontalLineTo(134f)
                verticalLineTo(54f)
                horizontalLineToRelative(10f)
                arcToRelative(34f, 34f, 0f, false, true, 34f, 34f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcToRelative(46.06f, 46.06f, 0f, false, false, -46f, -46f)
                horizontalLineTo(134f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(42f)
                horizontalLineTo(112f)
                arcToRelative(46f, 46f, 0f, false, false, 0f, 92f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(68f)
                horizontalLineTo(104f)
                arcToRelative(34f, 34f, 0f, false, true, -34f, -34f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                arcToRelative(46.06f, 46.06f, 0f, false, false, 46f, 46f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(214f)
                horizontalLineToRelative(18f)
                arcToRelative(46f, 46f, 0f, false, false, 0f, -92f)
                close()
                moveToRelative(-40f, 0f)
                arcToRelative(34f, 34f, 0f, false, true, 0f, -68f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(68f)
                close()
                moveToRelative(40f, 80f)
                horizontalLineTo(134f)
                verticalLineTo(134f)
                horizontalLineToRelative(18f)
                arcToRelative(34f, 34f, 0f, false, true, 0f, 68f)
                close()
            }
        }.build()
        return _CurrencyDollar!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyDollar: ImageVector? = null
