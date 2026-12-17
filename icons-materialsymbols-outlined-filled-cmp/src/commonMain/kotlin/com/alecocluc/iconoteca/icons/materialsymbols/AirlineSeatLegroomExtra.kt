package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AirlineSeatLegroomExtra: ImageVector
    get() {
        if (_AirlineSeatLegroomExtra != null) {
            return _AirlineSeatLegroomExtra!!
        }
        _AirlineSeatLegroomExtra = ImageVector.Builder(
            name = "AirlineSeatLegroomExtra",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 680f)
                lineTo(140f, 680f)
                quadTo(115f, 680f, 97.5f, 662.5f)
                quadTo(80f, 645f, 80f, 620f)
                lineTo(80f, 120f)
                lineTo(140f, 120f)
                lineTo(140f, 620f)
                lineTo(520f, 620f)
                lineTo(520f, 680f)
                close()
                moveTo(747f, 840f)
                lineTo(606f, 550f)
                lineTo(340f, 550f)
                quadTo(295f, 550f, 262.5f, 517.5f)
                quadTo(230f, 485f, 230f, 440f)
                lineTo(230f, 120f)
                lineTo(450f, 120f)
                lineTo(450f, 370f)
                lineTo(580f, 370f)
                quadTo(600f, 370f, 617f, 381f)
                quadTo(634f, 392f, 643f, 410f)
                lineTo(789f, 710f)
                lineTo(847f, 684f)
                quadTo(866f, 676f, 885.5f, 681f)
                quadTo(905f, 686f, 916f, 706f)
                quadTo(927f, 725f, 920f, 745f)
                quadTo(913f, 765f, 893f, 774f)
                lineTo(747f, 840f)
                close()
            }
        }.build()
        return _AirlineSeatLegroomExtra!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatLegroomExtra: ImageVector? = null
