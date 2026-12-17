package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Flight: ImageVector
    get() {
        if (_Flight != null) {
            return _Flight!!
        }
        _Flight = ImageVector.Builder(
            name = "Flight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(409f, 539f)
                lineTo(137f, 649f)
                quadTo(117f, 657f, 98.5f, 645f)
                quadTo(80f, 633f, 80f, 610f)
                lineTo(80f, 592f)
                quadTo(80f, 581f, 85f, 572.5f)
                quadTo(90f, 564f, 98f, 558f)
                lineTo(409f, 339f)
                lineTo(409f, 151f)
                quadTo(409f, 122f, 430f, 101f)
                quadTo(451f, 80f, 480f, 80f)
                quadTo(509f, 80f, 530f, 101f)
                quadTo(551f, 122f, 551f, 151f)
                lineTo(551f, 339f)
                lineTo(862f, 558f)
                quadTo(870f, 564f, 875f, 572.5f)
                quadTo(880f, 581f, 880f, 592f)
                lineTo(880f, 610f)
                quadTo(880f, 633f, 861.5f, 645f)
                quadTo(843f, 657f, 823f, 649f)
                lineTo(551f, 539f)
                lineTo(551f, 711f)
                lineTo(660f, 787f)
                quadTo(667f, 792f, 671f, 799.5f)
                quadTo(675f, 807f, 675f, 815f)
                lineTo(675f, 834f)
                quadTo(675f, 851f, 661.5f, 861.5f)
                quadTo(648f, 872f, 631f, 867f)
                lineTo(480f, 821f)
                lineTo(329f, 867f)
                quadTo(312f, 872f, 298.5f, 861.5f)
                quadTo(285f, 851f, 285f, 834f)
                lineTo(285f, 815f)
                quadTo(285f, 807f, 289f, 799.5f)
                quadTo(293f, 792f, 300f, 787f)
                lineTo(409f, 711f)
                lineTo(409f, 539f)
                close()
            }
        }.build()
        return _Flight!!
    }

@Suppress("ObjectPropertyName")
private var _Flight: ImageVector? = null
