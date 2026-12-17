package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Cleaning: ImageVector
    get() {
        if (_Cleaning != null) {
            return _Cleaning!!
        }
        _Cleaning = ImageVector.Builder(
            name = "Cleaning",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(493f, 235f)
                lineTo(493f, 190f)
                lineTo(413f, 275f)
                quadTo(412f, 276f, 397f, 280f)
                quadTo(388f, 280f, 383.5f, 273f)
                quadTo(379f, 266f, 383f, 258f)
                lineTo(418f, 175f)
                lineTo(418f, 140f)
                lineTo(390f, 140f)
                quadTo(377f, 140f, 368.5f, 131.5f)
                quadTo(360f, 123f, 360f, 110f)
                quadTo(360f, 97f, 368.5f, 88.5f)
                quadTo(377f, 80f, 390f, 80f)
                lineTo(605f, 80f)
                quadTo(621f, 80f, 630.5f, 89.5f)
                quadTo(640f, 99f, 640f, 115f)
                lineTo(640f, 148f)
                quadTo(640f, 152f, 639.5f, 155f)
                quadTo(639f, 158f, 637f, 161f)
                lineTo(600f, 235f)
                lineTo(493f, 235f)
                close()
                moveTo(380f, 880f)
                quadTo(355f, 880f, 337.5f, 862.5f)
                quadTo(320f, 845f, 320f, 820f)
                lineTo(320f, 602f)
                quadTo(320f, 594f, 322f, 587f)
                quadTo(324f, 580f, 328f, 573f)
                lineTo(476f, 306f)
                quadTo(484f, 292f, 497.5f, 283.5f)
                quadTo(511f, 275f, 528f, 275f)
                lineTo(610f, 275f)
                quadTo(623f, 275f, 631.5f, 283.5f)
                quadTo(640f, 292f, 640f, 305f)
                lineTo(640f, 820f)
                quadTo(640f, 845f, 622.5f, 862.5f)
                quadTo(605f, 880f, 580f, 880f)
                lineTo(380f, 880f)
                close()
            }
        }.build()
        return _Cleaning!!
    }

@Suppress("ObjectPropertyName")
private var _Cleaning: ImageVector? = null
