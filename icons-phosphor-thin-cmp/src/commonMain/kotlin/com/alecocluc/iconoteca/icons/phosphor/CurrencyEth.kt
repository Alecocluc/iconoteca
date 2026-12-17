package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CurrencyEth: ImageVector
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
                moveTo(219.15f, 125.53f)
                lineToRelative(-88f, -112f)
                arcToRelative(4f, 4f, 0f, false, false, -6.3f, 0f)
                lineToRelative(-88f, 112f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 4.94f)
                lineToRelative(88f, 112f)
                arcToRelative(4f, 4f, 0f, false, false, 6.3f, 0f)
                lineToRelative(88f, -112f)
                arcTo(4f, 4f, 0f, false, false, 219.15f, 125.53f)
                close()
                moveTo(132f, 27.57f)
                lineToRelative(77.71f, 98.9f)
                lineTo(132f, 161.79f)
                close()
                moveToRelative(-8f, 134.22f)
                lineTo(46.29f, 126.47f)
                lineTo(124f, 27.57f)
                close()
                moveToRelative(0f, 8.79f)
                verticalLineToRelative(57.85f)
                lineToRelative(-70.72f, -90f)
                close()
                moveToRelative(8f, 0f)
                lineToRelative(70.72f, -32.15f)
                lineToRelative(-70.72f, 90f)
                close()
            }
        }.build()
        return _CurrencyEth!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyEth: ImageVector? = null
