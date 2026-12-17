package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Binance: ImageVector
    get() {
        if (_Binance != null) {
            return _Binance!!
        }
        _Binance = ImageVector.Builder(
            name = "Binance",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.624f, 13.9202f)
                lineToRelative(2.7175f, 2.7154f)
                lineToRelative(-7.353f, 7.353f)
                lineToRelative(-7.353f, -7.352f)
                lineToRelative(2.7175f, -2.7164f)
                lineToRelative(4.6355f, 4.6595f)
                lineToRelative(4.6356f, -4.6595f)
                close()
                moveToRelative(4.6366f, -4.6366f)
                lineTo(24f, 12f)
                lineToRelative(-2.7154f, 2.7164f)
                lineTo(18.5682f, 12f)
                lineToRelative(2.6924f, -2.7164f)
                close()
                moveToRelative(-9.272f, 0.001f)
                lineToRelative(2.7163f, 2.6914f)
                lineToRelative(-2.7164f, 2.7174f)
                verticalLineToRelative(-0.001f)
                lineTo(9.2721f, 12f)
                lineToRelative(2.7164f, -2.7154f)
                close()
                moveToRelative(-9.2722f, -0.001f)
                lineTo(5.4088f, 12f)
                lineToRelative(-2.6914f, 2.6924f)
                lineTo(0f, 12f)
                lineToRelative(2.7164f, -2.7164f)
                close()
                moveTo(11.9885f, 0.0115f)
                lineToRelative(7.353f, 7.329f)
                lineToRelative(-2.7174f, 2.7154f)
                lineToRelative(-4.6356f, -4.6356f)
                lineToRelative(-4.6355f, 4.6595f)
                lineToRelative(-2.7174f, -2.7154f)
                lineToRelative(7.353f, -7.353f)
                close()
            }
        }.build()
        return _Binance!!
    }

@Suppress("ObjectPropertyName")
private var _Binance: ImageVector? = null
