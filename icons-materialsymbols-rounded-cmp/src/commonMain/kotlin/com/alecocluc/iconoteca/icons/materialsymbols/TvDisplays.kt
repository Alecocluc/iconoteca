package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TvDisplays: ImageVector
    get() {
        if (_TvDisplays != null) {
            return _TvDisplays!!
        }
        _TvDisplays = ImageVector.Builder(
            name = "TvDisplays",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(109.82f, 633f)
                quadTo(97f, 633f, 88.5f, 624.37f)
                quadTo(80f, 615.75f, 80f, 603f)
                lineTo(80f, 140f)
                quadTo(80f, 115.25f, 97.63f, 97.62f)
                quadTo(115.25f, 80f, 140f, 80f)
                lineTo(684f, 80f)
                quadTo(696.75f, 80f, 705.38f, 88.68f)
                quadTo(714f, 97.35f, 714f, 110.18f)
                quadTo(714f, 123f, 705.38f, 131.5f)
                quadTo(696.75f, 140f, 684f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 603f)
                quadTo(140f, 615.75f, 131.32f, 624.37f)
                quadTo(122.65f, 633f, 109.82f, 633f)
                close()
                moveTo(478f, 880f)
                quadTo(465.25f, 880f, 456.63f, 871.37f)
                quadTo(448f, 862.75f, 448f, 850f)
                lineTo(448f, 800f)
                lineTo(300f, 800f)
                quadTo(276f, 800f, 258f, 782f)
                quadTo(240f, 764f, 240f, 740f)
                lineTo(240f, 300f)
                quadTo(240f, 276f, 258f, 258f)
                quadTo(276f, 240f, 300f, 240f)
                lineTo(860f, 240f)
                quadTo(884f, 240f, 902f, 258f)
                quadTo(920f, 276f, 920f, 300f)
                lineTo(920f, 740f)
                quadTo(920f, 764f, 902f, 782f)
                quadTo(884f, 800f, 860f, 800f)
                lineTo(712f, 800f)
                lineTo(712f, 850f)
                quadTo(712f, 862.75f, 703.38f, 871.37f)
                quadTo(694.75f, 880f, 682f, 880f)
                lineTo(478f, 880f)
                close()
                moveTo(300f, 740f)
                lineTo(860f, 740f)
                lineTo(860f, 300f)
                lineTo(300f, 300f)
                lineTo(300f, 740f)
                close()
                moveTo(580f, 520f)
                close()
            }
        }.build()
        return _TvDisplays!!
    }

@Suppress("ObjectPropertyName")
private var _TvDisplays: ImageVector? = null
