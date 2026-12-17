package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CurrencyEth: ImageVector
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
                moveTo(220.72f, 124.29f)
                lineToRelative(-88f, -112f)
                arcToRelative(6f, 6f, 0f, false, false, -9.44f, 0f)
                lineToRelative(-88f, 112f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 7.42f)
                lineToRelative(88f, 112f)
                arcToRelative(6f, 6f, 0f, false, false, 9.44f, 0f)
                lineToRelative(88f, -112f)
                arcTo(6f, 6f, 0f, false, false, 220.72f, 124.29f)
                close()
                moveTo(134f, 33.35f)
                lineToRelative(72.56f, 92.35f)
                lineToRelative(-72.56f, 33f)
                close()
                moveTo(122f, 158.68f)
                lineToRelative(-72.56f, -33f)
                lineTo(122f, 33.35f)
                close()
                moveToRelative(0f, 13.18f)
                verticalLineToRelative(50.79f)
                lineToRelative(-62.08f, -79f)
                close()
                moveToRelative(12f, 0f)
                lineToRelative(62.08f, -28.21f)
                lineToRelative(-62.08f, 79f)
                close()
            }
        }.build()
        return _CurrencyEth!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyEth: ImageVector? = null
