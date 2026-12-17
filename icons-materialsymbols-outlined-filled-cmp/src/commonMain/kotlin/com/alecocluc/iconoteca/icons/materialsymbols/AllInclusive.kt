package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AllInclusive: ImageVector
    get() {
        if (_AllInclusive != null) {
            return _AllInclusive!!
        }
        _AllInclusive = ImageVector.Builder(
            name = "AllInclusive",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 700f)
                quadTo(122f, 700f, 61f, 634.5f)
                quadTo(0f, 569f, 0f, 478f)
                quadTo(0f, 388f, 61.5f, 324f)
                quadTo(123f, 260f, 212f, 260f)
                quadTo(248f, 260f, 281.5f, 272f)
                quadTo(315f, 284f, 341f, 309f)
                lineTo(434f, 399f)
                lineTo(392f, 441f)
                lineTo(303f, 354f)
                quadTo(285f, 336f, 261.5f, 328f)
                quadTo(238f, 320f, 212f, 320f)
                quadTo(148f, 320f, 104f, 366.5f)
                quadTo(60f, 413f, 60f, 478f)
                quadTo(60f, 544f, 103.5f, 592f)
                quadTo(147f, 640f, 212f, 640f)
                quadTo(237f, 640f, 260.5f, 632f)
                quadTo(284f, 624f, 303f, 607f)
                lineTo(619f, 309f)
                quadTo(645f, 284f, 678.5f, 272f)
                quadTo(712f, 260f, 747f, 260f)
                quadTo(837f, 260f, 898.5f, 324f)
                quadTo(960f, 388f, 960f, 478f)
                quadTo(960f, 569f, 898.5f, 634.5f)
                quadTo(837f, 700f, 747f, 700f)
                quadTo(712f, 700f, 678f, 688.5f)
                quadTo(644f, 677f, 619f, 652f)
                lineTo(528f, 562f)
                lineTo(570f, 520f)
                lineTo(657f, 607f)
                quadTo(674f, 624f, 698f, 632f)
                quadTo(722f, 640f, 747f, 640f)
                quadTo(812f, 640f, 856f, 592f)
                quadTo(900f, 544f, 900f, 478f)
                quadTo(900f, 413f, 855.5f, 366.5f)
                quadTo(811f, 320f, 747f, 320f)
                quadTo(722f, 320f, 698.5f, 329f)
                quadTo(675f, 338f, 657f, 355f)
                lineTo(341f, 653f)
                quadTo(315f, 677f, 281f, 688.5f)
                quadTo(247f, 700f, 212f, 700f)
                close()
            }
        }.build()
        return _AllInclusive!!
    }

@Suppress("ObjectPropertyName")
private var _AllInclusive: ImageVector? = null
