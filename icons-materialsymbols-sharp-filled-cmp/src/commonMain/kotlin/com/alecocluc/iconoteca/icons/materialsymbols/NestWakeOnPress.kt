package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.NestWakeOnPress: ImageVector
    get() {
        if (_NestWakeOnPress != null) {
            return _NestWakeOnPress!!
        }
        _NestWakeOnPress = ImageVector.Builder(
            name = "NestWakeOnPress",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 519f)
                lineTo(780f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 519f)
                lineTo(780f, 519f)
                close()
                moveTo(284f, 840f)
                lineTo(80f, 623f)
                lineTo(131f, 570f)
                lineTo(280f, 602f)
                lineTo(280f, 180f)
                quadTo(280f, 154f, 297f, 137f)
                quadTo(314f, 120f, 340f, 120f)
                quadTo(366f, 120f, 383f, 137f)
                quadTo(400f, 154f, 400f, 180f)
                lineTo(400f, 420f)
                lineTo(456f, 420f)
                lineTo(687f, 537f)
                lineTo(643f, 840f)
                lineTo(284f, 840f)
                close()
            }
        }.build()
        return _NestWakeOnPress!!
    }

@Suppress("ObjectPropertyName")
private var _NestWakeOnPress: ImageVector? = null
