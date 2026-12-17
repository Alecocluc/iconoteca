package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BacklightHighOff: ImageVector
    get() {
        if (_BacklightHighOff != null) {
            return _BacklightHighOff!!
        }
        _BacklightHighOff = ImageVector.Builder(
            name = "BacklightHighOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 590f)
                lineTo(40f, 530f)
                lineTo(190f, 530f)
                lineTo(190f, 590f)
                lineTo(40f, 590f)
                close()
                moveTo(450f, 280f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 280f)
                lineTo(450f, 280f)
                close()
                moveTo(698f, 384f)
                lineTo(656f, 341f)
                lineTo(771f, 226f)
                lineTo(813f, 269f)
                lineTo(698f, 384f)
                close()
                moveTo(770f, 590f)
                lineTo(770f, 530f)
                lineTo(920f, 530f)
                lineTo(920f, 590f)
                lineTo(770f, 590f)
                close()
                moveTo(813f, 899f)
                lineTo(634f, 720f)
                lineTo(280f, 720f)
                lineTo(280f, 620f)
                lineTo(534f, 620f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
            }
        }.build()
        return _BacklightHighOff!!
    }

@Suppress("ObjectPropertyName")
private var _BacklightHighOff: ImageVector? = null
