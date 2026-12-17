package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Subway: ImageVector
    get() {
        if (_Subway != null) {
            return _Subway!!
        }
        _Subway = ImageVector.Builder(
            name = "Subway",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 346f)
                quadTo(80f, 264f, 122.5f, 202f)
                quadTo(165f, 140f, 241f, 110f)
                quadTo(297f, 89f, 360f, 84.5f)
                quadTo(423f, 80f, 480f, 80f)
                quadTo(537f, 80f, 600.5f, 84.5f)
                quadTo(664f, 89f, 720f, 110f)
                quadTo(796f, 140f, 838f, 202f)
                quadTo(880f, 264f, 880f, 346f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(347f, 820f)
                lineTo(428f, 739f)
                lineTo(532f, 739f)
                lineTo(613f, 820f)
                lineTo(661f, 820f)
                lineTo(661f, 800f)
                lineTo(600f, 739f)
                quadTo(647f, 739f, 683.5f, 707.5f)
                quadTo(720f, 676f, 720f, 620f)
                lineTo(720f, 357f)
                quadTo(720f, 285f, 645f, 262.5f)
                quadTo(570f, 240f, 480f, 240f)
                quadTo(374f, 240f, 307f, 262.5f)
                quadTo(240f, 285f, 240f, 357f)
                lineTo(240f, 620f)
                quadTo(240f, 680f, 281f, 709.5f)
                quadTo(322f, 739f, 360f, 739f)
                lineTo(299f, 800f)
                lineTo(299f, 820f)
                lineTo(347f, 820f)
                close()
                moveTo(285f, 532f)
                lineTo(285f, 357f)
                lineTo(675f, 357f)
                lineTo(675f, 532f)
                lineTo(285f, 532f)
                close()
                moveTo(592f, 648f)
                quadTo(581f, 637f, 581f, 620f)
                quadTo(581f, 603f, 592f, 592f)
                quadTo(603f, 581f, 620f, 581f)
                quadTo(637f, 581f, 648f, 592f)
                quadTo(659f, 603f, 659f, 620f)
                quadTo(659f, 637f, 648f, 648f)
                quadTo(637f, 659f, 620f, 659f)
                quadTo(603f, 659f, 592f, 648f)
                close()
                moveTo(312f, 648f)
                quadTo(301f, 637f, 301f, 620f)
                quadTo(301f, 603f, 312f, 592f)
                quadTo(323f, 581f, 340f, 581f)
                quadTo(357f, 581f, 368f, 592f)
                quadTo(379f, 603f, 379f, 620f)
                quadTo(379f, 637f, 368f, 648f)
                quadTo(357f, 659f, 340f, 659f)
                quadTo(323f, 659f, 312f, 648f)
                close()
            }
        }.build()
        return _Subway!!
    }

@Suppress("ObjectPropertyName")
private var _Subway: ImageVector? = null
