package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Rtt: ImageVector
    get() {
        if (_Rtt != null) {
            return _Rtt!!
        }
        _Rtt = ImageVector.Builder(
            name = "Rtt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(375f, 840f)
                lineTo(388f, 758f)
                lineTo(481f, 758f)
                lineTo(570f, 202f)
                lineTo(439f, 202f)
                lineTo(406f, 402f)
                lineTo(321f, 402f)
                lineTo(367f, 120f)
                lineTo(885f, 120f)
                lineTo(839f, 402f)
                lineTo(754f, 402f)
                lineTo(786f, 202f)
                lineTo(655f, 202f)
                lineTo(566f, 758f)
                lineTo(659f, 758f)
                lineTo(646f, 840f)
                lineTo(375f, 840f)
                close()
                moveTo(154f, 260f)
                lineTo(164f, 200f)
                lineTo(293f, 200f)
                lineTo(283f, 260f)
                lineTo(154f, 260f)
                close()
                moveTo(128f, 425f)
                lineTo(138f, 365f)
                lineTo(267f, 365f)
                lineTo(257f, 425f)
                lineTo(128f, 425f)
                close()
                moveTo(75f, 755f)
                lineTo(85f, 695f)
                lineTo(314f, 695f)
                lineTo(305f, 755f)
                lineTo(75f, 755f)
                close()
                moveTo(102f, 590f)
                lineTo(112f, 530f)
                lineTo(341f, 530f)
                lineTo(331f, 590f)
                lineTo(102f, 590f)
                close()
            }
        }.build()
        return _Rtt!!
    }

@Suppress("ObjectPropertyName")
private var _Rtt: ImageVector? = null
