package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CurrencyKrw: ImageVector
    get() {
        if (_CurrencyKrw != null) {
            return _CurrencyKrw!!
        }
        _CurrencyKrw = ImageVector.Builder(
            name = "CurrencyKrw",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 132f)
                horizontalLineTo(211.94f)
                lineToRelative(23.77f, -58.49f)
                arcToRelative(4f, 4f, 0f, true, false, -7.42f, -3f)
                lineToRelative(-25f, 61.51f)
                horizontalLineTo(156.69f)
                lineToRelative(-25f, -61.51f)
                arcToRelative(4f, 4f, 0f, false, false, -7.42f, 0f)
                lineTo(99.31f, 132f)
                horizontalLineTo(52.69f)
                lineToRelative(-25f, -61.51f)
                arcToRelative(4f, 4f, 0f, false, false, -7.42f, 3f)
                lineTo(44.06f, 132f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(47.31f)
                lineToRelative(25f, 61.51f)
                arcToRelative(4f, 4f, 0f, false, false, 7.42f, 0f)
                lineToRelative(25f, -61.51f)
                horizontalLineToRelative(46.62f)
                lineToRelative(25f, 61.51f)
                arcToRelative(4f, 4f, 0f, false, false, 7.42f, 0f)
                lineToRelative(25f, -61.51f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(76f, 189.37f)
                lineTo(55.94f, 140f)
                horizontalLineTo(96.06f)
                close()
                moveTo(107.94f, 132f)
                lineTo(128f, 82.63f)
                lineTo(148.06f, 132f)
                close()
                moveTo(180f, 189.37f)
                lineTo(159.94f, 140f)
                horizontalLineToRelative(40.12f)
                close()
            }
        }.build()
        return _CurrencyKrw!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyKrw: ImageVector? = null
