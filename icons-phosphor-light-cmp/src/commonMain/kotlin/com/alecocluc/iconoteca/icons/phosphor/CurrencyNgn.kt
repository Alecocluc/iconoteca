package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CurrencyNgn: ImageVector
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
            ) {
                moveTo(216f, 138f)
                horizontalLineTo(198f)
                verticalLineTo(118f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(198f)
                verticalLineTo(46f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(60f)
                horizontalLineTo(118.44f)
                lineTo(68.73f, 42.31f)
                arcTo(6f, 6f, 0f, false, false, 58f, 46f)
                verticalLineToRelative(60f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(58f)
                verticalLineToRelative(20f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(58f)
                verticalLineToRelative(60f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(150f)
                horizontalLineToRelative(67.56f)
                lineToRelative(49.71f, 63.69f)
                arcTo(6f, 6f, 0f, false, false, 198f, 210f)
                verticalLineTo(150f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(-30f, -20f)
                verticalLineToRelative(20f)
                horizontalLineTo(143.42f)
                lineToRelative(-15.61f, -20f)
                close()
                moveTo(70f, 63.44f)
                lineTo(103.22f, 106f)
                horizontalLineTo(70f)
                close()
                moveTo(70f, 138f)
                verticalLineTo(118f)
                horizontalLineToRelative(42.58f)
                lineToRelative(15.61f, 20f)
                close()
                moveToRelative(116f, 54.56f)
                lineTo(152.78f, 150f)
                horizontalLineTo(186f)
                close()
            }
        }.build()
        return _CurrencyNgn!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyNgn: ImageVector? = null
