package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CurrencyEth: ImageVector
    get() {
        if (_CurrencyEth != null) {
            return _CurrencyEth!!
        }
        _CurrencyEth = ImageVector.Builder(
            name = "CurrencyEth",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 128f)
                lineTo(128f, 240f)
                lineTo(40f, 128f)
                lineToRelative(88f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222.29f, 123.06f)
                lineToRelative(-88f, -112f)
                arcToRelative(8f, 8f, 0f, false, false, -12.58f, 0f)
                lineToRelative(-88f, 112f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 9.88f)
                lineToRelative(88f, 112f)
                arcToRelative(8f, 8f, 0f, false, false, 12.58f, 0f)
                lineToRelative(88f, -112f)
                arcTo(8f, 8f, 0f, false, false, 222.29f, 123.06f)
                close()
                moveTo(136f, 39.13f)
                lineToRelative(67.42f, 85.8f)
                lineTo(136f, 155.58f)
                close()
                moveTo(120f, 155.58f)
                lineTo(52.58f, 124.93f)
                lineTo(120f, 39.13f)
                close()
                moveToRelative(0f, 17.57f)
                verticalLineToRelative(43.72f)
                lineToRelative(-53.43f, -68f)
                close()
                moveToRelative(16f, 0f)
                lineToRelative(53.43f, -24.29f)
                lineToRelative(-53.43f, 68f)
                close()
            }
        }.build()
        return _CurrencyEth!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyEth: ImageVector? = null
