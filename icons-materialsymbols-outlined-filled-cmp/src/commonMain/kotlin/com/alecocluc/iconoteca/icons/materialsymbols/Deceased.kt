package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Deceased: ImageVector
    get() {
        if (_Deceased != null) {
            return _Deceased!!
        }
        _Deceased = ImageVector.Builder(
            name = "Deceased",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 880f)
                quadTo(340f, 880f, 270f, 810f)
                quadTo(200f, 740f, 200f, 640f)
                lineTo(200f, 560f)
                quadTo(271f, 559f, 334f, 589f)
                quadTo(397f, 619f, 440f, 670f)
                lineTo(440f, 518f)
                quadTo(354f, 504f, 297f, 437f)
                quadTo(240f, 370f, 240f, 280f)
                lineTo(240f, 123f)
                quadTo(240f, 103f, 258f, 95f)
                quadTo(276f, 87f, 290f, 100f)
                lineTo(380f, 178f)
                lineTo(457f, 85f)
                quadTo(466f, 74f, 480f, 74f)
                quadTo(494f, 74f, 503f, 85f)
                lineTo(580f, 178f)
                lineTo(670f, 100f)
                quadTo(684f, 87f, 702f, 95f)
                quadTo(720f, 103f, 720f, 123f)
                lineTo(720f, 280f)
                quadTo(720f, 370f, 663f, 437f)
                quadTo(606f, 504f, 520f, 518f)
                lineTo(520f, 670f)
                quadTo(563f, 619f, 626f, 589f)
                quadTo(689f, 559f, 760f, 560f)
                lineTo(760f, 640f)
                quadTo(760f, 740f, 690f, 810f)
                quadTo(620f, 880f, 520f, 880f)
                lineTo(440f, 880f)
                close()
            }
        }.build()
        return _Deceased!!
    }

@Suppress("ObjectPropertyName")
private var _Deceased: ImageVector? = null
