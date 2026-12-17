package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ProcessChart: ImageVector
    get() {
        if (_ProcessChart != null) {
            return _ProcessChart!!
        }
        _ProcessChart = ImageVector.Builder(
            name = "ProcessChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(99f, 719f)
                quadTo(88f, 714f, 84.5f, 702.5f)
                quadTo(81f, 691f, 86f, 680f)
                lineTo(303f, 253f)
                quadTo(308f, 242f, 320f, 239f)
                quadTo(332f, 236f, 343f, 241f)
                quadTo(354f, 246f, 357.5f, 257.5f)
                quadTo(361f, 269f, 356f, 280f)
                lineTo(139f, 707f)
                quadTo(134f, 718f, 122f, 721f)
                quadTo(110f, 724f, 99f, 719f)
                close()
                moveTo(348.5f, 702.5f)
                quadTo(345f, 691f, 350f, 680f)
                lineTo(567f, 253f)
                quadTo(572f, 242f, 584f, 239f)
                quadTo(596f, 236f, 607f, 241f)
                quadTo(618f, 246f, 621.5f, 257.5f)
                quadTo(625f, 269f, 620f, 280f)
                lineTo(403f, 707f)
                quadTo(398f, 718f, 386f, 721f)
                quadTo(374f, 724f, 363f, 719f)
                quadTo(352f, 714f, 348.5f, 702.5f)
                close()
                moveTo(612.5f, 702.5f)
                quadTo(609f, 691f, 614f, 680f)
                lineTo(831f, 253f)
                quadTo(836f, 242f, 848f, 239f)
                quadTo(860f, 236f, 871f, 241f)
                quadTo(882f, 246f, 885.5f, 257.5f)
                quadTo(889f, 269f, 884f, 280f)
                lineTo(667f, 707f)
                quadTo(662f, 718f, 650f, 721f)
                quadTo(638f, 724f, 627f, 719f)
                quadTo(616f, 714f, 612.5f, 702.5f)
                close()
            }
        }.build()
        return _ProcessChart!!
    }

@Suppress("ObjectPropertyName")
private var _ProcessChart: ImageVector? = null
