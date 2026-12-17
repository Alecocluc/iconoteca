package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CurrencyKrw: ImageVector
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
                moveTo(240f, 124f)
                horizontalLineTo(223.83f)
                lineToRelative(19.29f, -47.48f)
                arcToRelative(12f, 12f, 0f, false, false, -22.24f, -9f)
                lineToRelative(-23f, 56.51f)
                horizontalLineTo(162.08f)
                lineToRelative(-23f, -56.51f)
                arcToRelative(12f, 12f, 0f, false, false, -22.24f, 0f)
                lineTo(93.92f, 124f)
                horizontalLineTo(58.08f)
                lineToRelative(-23f, -56.51f)
                arcToRelative(12f, 12f, 0f, false, false, -22.24f, 9f)
                lineTo(32.17f, 124f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(41.92f)
                lineToRelative(23f, 56.52f)
                arcToRelative(12f, 12f, 0f, false, false, 22.24f, 0f)
                lineToRelative(23f, -56.52f)
                horizontalLineToRelative(35.84f)
                lineToRelative(23f, 56.52f)
                arcToRelative(12f, 12f, 0f, false, false, 22.24f, 0f)
                lineToRelative(23f, -56.52f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(76f, 168.12f)
                lineTo(67.83f, 148f)
                horizontalLineTo(84.17f)
                close()
                moveTo(119.83f, 124f)
                lineTo(128f, 103.89f)
                lineTo(136.17f, 124f)
                close()
                moveTo(180f, 168.12f)
                lineTo(171.83f, 148f)
                horizontalLineToRelative(16.34f)
                close()
            }
        }.build()
        return _CurrencyKrw!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyKrw: ImageVector? = null
