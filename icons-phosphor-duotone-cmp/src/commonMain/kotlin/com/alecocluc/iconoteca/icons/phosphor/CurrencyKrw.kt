package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CurrencyKrw: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(50f, 136f)
                horizontalLineToRelative(52f)
                lineTo(76f, 200f)
                close()
                moveToRelative(52f, 0f)
                horizontalLineToRelative(52f)
                lineTo(128f, 72f)
                close()
                moveToRelative(52f, 0f)
                lineToRelative(26f, 64f)
                lineToRelative(26f, -64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 128f)
                horizontalLineTo(217.89f)
                lineToRelative(21.52f, -53f)
                arcToRelative(8f, 8f, 0f, true, false, -14.82f, -6f)
                lineToRelative(-24f, 59f)
                horizontalLineTo(159.38f)
                lineToRelative(-24f, -59f)
                arcToRelative(8f, 8f, 0f, false, false, -14.82f, 0f)
                lineToRelative(-24f, 59f)
                horizontalLineTo(55.38f)
                lineToRelative(-24f, -59f)
                arcToRelative(8f, 8f, 0f, false, false, -14.82f, 6f)
                lineToRelative(21.52f, 53f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(44.61f)
                lineToRelative(24f, 59f)
                arcToRelative(8f, 8f, 0f, false, false, 14.82f, 0f)
                lineToRelative(24f, -59f)
                horizontalLineToRelative(41.24f)
                lineToRelative(24f, 59f)
                arcToRelative(8f, 8f, 0f, false, false, 14.82f, 0f)
                lineToRelative(24f, -59f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(76f, 178.75f)
                lineTo(61.88f, 144f)
                horizontalLineTo(90.12f)
                close()
                moveTo(113.88f, 128f)
                lineTo(128f, 93.26f)
                lineTo(142.12f, 128f)
                close()
                moveTo(180f, 178.75f)
                lineTo(165.88f, 144f)
                horizontalLineToRelative(28.24f)
                close()
            }
        }.build()
        return _CurrencyKrw!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyKrw: ImageVector? = null
