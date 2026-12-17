package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CurrencyKrw: ImageVector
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
                moveTo(240f, 130f)
                horizontalLineTo(214.91f)
                lineToRelative(22.65f, -55.74f)
                arcToRelative(6f, 6f, 0f, false, false, -11.12f, -4.52f)
                lineTo(202f, 130f)
                horizontalLineTo(158f)
                lineTo(133.56f, 69.74f)
                arcToRelative(6f, 6f, 0f, false, false, -11.12f, 0f)
                lineTo(98f, 130f)
                horizontalLineTo(54f)
                lineTo(29.56f, 69.74f)
                arcToRelative(6f, 6f, 0f, true, false, -11.12f, 4.52f)
                lineTo(41.09f, 130f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(46f)
                lineToRelative(24.48f, 60.26f)
                arcToRelative(6f, 6f, 0f, false, false, 11.12f, 0f)
                lineTo(106f, 142f)
                horizontalLineTo(150f)
                lineToRelative(24.48f, 60.26f)
                arcToRelative(6f, 6f, 0f, false, false, 11.12f, 0f)
                lineTo(210f, 142f)
                horizontalLineToRelative(30f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(76f, 184.06f)
                lineTo(58.91f, 142f)
                horizontalLineTo(93.09f)
                close()
                moveTo(110.91f, 130f)
                lineTo(128f, 87.94f)
                lineTo(145.09f, 130f)
                close()
                moveTo(180f, 184.06f)
                lineTo(162.91f, 142f)
                horizontalLineToRelative(34.18f)
                close()
            }
        }.build()
        return _CurrencyKrw!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyKrw: ImageVector? = null
