package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AltRoute: ImageVector
    get() {
        if (_AltRoute != null) {
            return _AltRoute!!
        }
        _AltRoute = ImageVector.Builder(
            name = "AltRoute",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 880f)
                lineTo(450f, 680f)
                quadTo(450f, 632f, 434f, 601f)
                quadTo(418f, 570f, 385f, 537f)
                lineTo(428f, 494f)
                quadTo(441f, 505f, 455.5f, 524f)
                quadTo(470f, 543f, 480f, 559f)
                quadTo(497f, 533f, 513.5f, 514f)
                quadTo(530f, 495f, 545f, 482f)
                quadTo(603f, 435f, 628.5f, 368.5f)
                quadTo(654f, 302f, 648f, 194f)
                lineTo(558f, 284f)
                lineTo(516f, 242f)
                lineTo(678f, 80f)
                lineTo(840f, 242f)
                lineTo(798f, 284f)
                lineTo(708f, 194f)
                quadTo(713f, 320f, 683.5f, 392.5f)
                quadTo(654f, 465f, 585f, 528f)
                quadTo(541f, 568f, 525.5f, 601f)
                quadTo(510f, 634f, 510f, 680f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                close()
                moveTo(258f, 324f)
                quadTo(254f, 306f, 251.5f, 271.5f)
                quadTo(249f, 237f, 251f, 195f)
                lineTo(162f, 284f)
                lineTo(120f, 242f)
                lineTo(282f, 80f)
                lineTo(444f, 242f)
                lineTo(402f, 284f)
                lineTo(312f, 194f)
                quadTo(310f, 232f, 311f, 260.5f)
                quadTo(312f, 289f, 316f, 310f)
                lineTo(258f, 324f)
                close()
                moveTo(342f, 495f)
                quadTo(325f, 477f, 304.5f, 447.5f)
                quadTo(284f, 418f, 273f, 383f)
                lineTo(332f, 368f)
                quadTo(341f, 393f, 356f, 416f)
                quadTo(371f, 439f, 384f, 453f)
                lineTo(342f, 495f)
                close()
            }
        }.build()
        return _AltRoute!!
    }

@Suppress("ObjectPropertyName")
private var _AltRoute: ImageVector? = null
