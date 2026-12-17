package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FlashOff: ImageVector
    get() {
        if (_FlashOff != null) {
            return _FlashOff!!
        }
        _FlashOff = ImageVector.Builder(
            name = "FlashOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 80f)
                lineTo(680f, 80f)
                lineTo(600f, 360f)
                lineTo(760f, 360f)
                lineTo(632f, 546f)
                lineTo(589f, 503f)
                lineTo(646f, 420f)
                lineTo(520f, 420f)
                lineTo(601f, 140f)
                lineTo(340f, 140f)
                lineTo(340f, 254f)
                lineTo(280f, 194f)
                lineTo(280f, 80f)
                close()
                moveTo(400f, 880f)
                lineTo(400f, 560f)
                lineTo(280f, 560f)
                lineTo(280f, 366f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                lineTo(561f, 647f)
                lineTo(400f, 880f)
                close()
                moveTo(464f, 378f)
                close()
            }
        }.build()
        return _FlashOff!!
    }

@Suppress("ObjectPropertyName")
private var _FlashOff: ImageVector? = null
