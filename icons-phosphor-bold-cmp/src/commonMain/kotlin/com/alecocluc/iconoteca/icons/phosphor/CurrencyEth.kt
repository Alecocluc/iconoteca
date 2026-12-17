package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CurrencyEth: ImageVector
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
            ) {
                moveTo(225.44f, 120.59f)
                lineToRelative(-88f, -112f)
                arcToRelative(12f, 12f, 0f, false, false, -18.88f, 0f)
                lineToRelative(-88f, 112f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 14.82f)
                lineToRelative(0.6f, 0.76f)
                arcToRelative(3.72f, 3.72f, 0f, false, false, 0.44f, 0.56f)
                lineToRelative(87f, 110.68f)
                arcToRelative(12f, 12f, 0f, false, false, 18.88f, 0f)
                lineToRelative(88f, -112f)
                arcTo(12f, 12f, 0f, false, false, 225.44f, 120.59f)
                close()
                moveTo(140f, 50.7f)
                lineToRelative(57.12f, 72.7f)
                lineToRelative(-57.12f, 26f)
                close()
                moveToRelative(-24f, 98.66f)
                lineToRelative(-57.12f, -26f)
                lineTo(116f, 50.7f)
                close()
                moveToRelative(0f, 26.37f)
                verticalLineTo(205.3f)
                lineToRelative(-36.15f, -46f)
                close()
                moveToRelative(24f, 0f)
                lineToRelative(36.15f, -16.43f)
                lineTo(140f, 205.3f)
                close()
            }
        }.build()
        return _CurrencyEth!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyEth: ImageVector? = null
