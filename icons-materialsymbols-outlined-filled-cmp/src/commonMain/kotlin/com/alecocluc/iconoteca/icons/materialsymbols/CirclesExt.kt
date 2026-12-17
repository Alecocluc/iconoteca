package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CirclesExt: ImageVector
    get() {
        if (_CirclesExt != null) {
            return _CirclesExt!!
        }
        _CirclesExt = ImageVector.Builder(
            name = "CirclesExt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(123.5f, 796.5f)
                quadTo(80f, 753f, 80f, 690f)
                quadTo(80f, 627f, 123.5f, 583.5f)
                quadTo(167f, 540f, 230f, 540f)
                quadTo(293f, 540f, 336.5f, 583.5f)
                quadTo(380f, 627f, 380f, 690f)
                quadTo(380f, 753f, 336.5f, 796.5f)
                quadTo(293f, 840f, 230f, 840f)
                quadTo(167f, 840f, 123.5f, 796.5f)
                close()
                moveTo(624.5f, 796.5f)
                quadTo(581f, 753f, 581f, 690f)
                quadTo(581f, 627f, 624.5f, 583.5f)
                quadTo(668f, 540f, 731f, 540f)
                quadTo(794f, 540f, 837.5f, 583.5f)
                quadTo(881f, 627f, 881f, 690f)
                quadTo(881f, 753f, 837.5f, 796.5f)
                quadTo(794f, 840f, 731f, 840f)
                quadTo(668f, 840f, 624.5f, 796.5f)
                close()
                moveTo(431.5f, 573.5f)
                quadTo(411f, 553f, 411f, 524f)
                quadTo(411f, 495f, 431.5f, 474.5f)
                quadTo(452f, 454f, 481f, 454f)
                quadTo(510f, 454f, 530.5f, 474.5f)
                quadTo(551f, 495f, 551f, 524f)
                quadTo(551f, 553f, 530.5f, 573.5f)
                quadTo(510f, 594f, 481f, 594f)
                quadTo(452f, 594f, 431.5f, 573.5f)
                close()
                moveTo(374.5f, 336.5f)
                quadTo(331f, 293f, 331f, 230f)
                quadTo(331f, 167f, 374.5f, 123.5f)
                quadTo(418f, 80f, 481f, 80f)
                quadTo(544f, 80f, 587.5f, 123.5f)
                quadTo(631f, 167f, 631f, 230f)
                quadTo(631f, 293f, 587.5f, 336.5f)
                quadTo(544f, 380f, 481f, 380f)
                quadTo(418f, 380f, 374.5f, 336.5f)
                close()
            }
        }.build()
        return _CirclesExt!!
    }

@Suppress("ObjectPropertyName")
private var _CirclesExt: ImageVector? = null
