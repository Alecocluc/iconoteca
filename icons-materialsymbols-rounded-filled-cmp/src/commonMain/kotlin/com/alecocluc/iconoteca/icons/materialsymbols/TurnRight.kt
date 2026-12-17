package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TurnRight: ImageVector
    get() {
        if (_TurnRight != null) {
            return _TurnRight!!
        }
        _TurnRight = ImageVector.Builder(
            name = "TurnRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 770f)
                lineTo(280f, 432f)
                quadTo(280f, 407f, 297.5f, 389.5f)
                quadTo(315f, 372f, 340f, 372f)
                lineTo(726f, 372f)
                lineTo(657f, 303f)
                quadTo(648f, 294f, 648f, 282f)
                quadTo(648f, 270f, 657f, 261f)
                quadTo(666f, 252f, 678f, 252f)
                quadTo(690f, 252f, 699f, 261f)
                lineTo(819f, 381f)
                quadTo(828f, 390f, 828f, 402f)
                quadTo(828f, 414f, 819f, 423f)
                lineTo(699f, 543f)
                quadTo(690f, 552f, 678f, 552f)
                quadTo(666f, 552f, 657f, 543f)
                quadTo(648f, 534f, 648f, 522f)
                quadTo(648f, 510f, 657f, 501f)
                lineTo(726f, 432f)
                lineTo(340f, 432f)
                lineTo(340f, 770f)
                quadTo(340f, 783f, 331.5f, 791.5f)
                quadTo(323f, 800f, 310f, 800f)
                quadTo(297f, 800f, 288.5f, 791.5f)
                quadTo(280f, 783f, 280f, 770f)
                close()
            }
        }.build()
        return _TurnRight!!
    }

@Suppress("ObjectPropertyName")
private var _TurnRight: ImageVector? = null
