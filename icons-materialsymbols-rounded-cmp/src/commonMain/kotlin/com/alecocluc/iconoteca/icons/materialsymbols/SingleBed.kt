package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SingleBed: ImageVector
    get() {
        if (_SingleBed != null) {
            return _SingleBed!!
        }
        _SingleBed = ImageVector.Builder(
            name = "SingleBed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 466f)
                quadTo(160f, 440.1f, 177f, 422.05f)
                quadTo(194f, 404f, 220f, 404f)
                lineTo(246f, 404f)
                lineTo(246f, 260f)
                quadTo(246f, 235.25f, 263.63f, 217.62f)
                quadTo(281.25f, 200f, 306f, 200f)
                lineTo(653f, 200f)
                quadTo(677.75f, 200f, 695.38f, 217.62f)
                quadTo(713f, 235.25f, 713f, 260f)
                lineTo(713f, 404f)
                lineTo(740f, 404f)
                quadTo(764.75f, 404f, 782.38f, 421.62f)
                quadTo(800f, 439.25f, 800f, 464f)
                lineTo(800f, 634f)
                quadTo(800f, 653f, 786.5f, 666.5f)
                quadTo(773f, 680f, 754f, 680f)
                lineTo(737f, 749f)
                quadTo(735.44f, 754.08f, 731.56f, 757.04f)
                quadTo(727.67f, 760f, 723f, 760f)
                lineTo(715f, 760f)
                quadTo(710.33f, 760f, 706.44f, 757.04f)
                quadTo(702.56f, 754.08f, 701f, 749f)
                lineTo(684f, 680f)
                lineTo(277f, 680f)
                lineTo(259f, 749f)
                quadTo(257.44f, 754.08f, 253.56f, 757.04f)
                quadTo(249.67f, 760f, 245f, 760f)
                lineTo(237f, 760f)
                quadTo(232.33f, 760f, 228.44f, 757.04f)
                quadTo(224.56f, 754.08f, 223f, 749f)
                lineTo(206f, 680f)
                quadTo(187f, 680f, 173.5f, 666.5f)
                quadTo(160f, 653f, 160f, 634f)
                lineTo(160f, 466f)
                close()
                moveTo(510f, 404f)
                lineTo(653f, 404f)
                lineTo(653f, 260f)
                lineTo(510f, 260f)
                lineTo(510f, 404f)
                close()
                moveTo(306f, 404f)
                lineTo(450f, 404f)
                lineTo(450f, 260f)
                lineTo(306f, 260f)
                lineTo(306f, 404f)
                close()
                moveTo(220f, 620f)
                lineTo(740f, 620f)
                lineTo(740f, 464f)
                lineTo(220f, 464f)
                lineTo(220f, 620f)
                close()
                moveTo(740f, 620f)
                lineTo(220f, 620f)
                lineTo(740f, 620f)
                close()
            }
        }.build()
        return _SingleBed!!
    }

@Suppress("ObjectPropertyName")
private var _SingleBed: ImageVector? = null
