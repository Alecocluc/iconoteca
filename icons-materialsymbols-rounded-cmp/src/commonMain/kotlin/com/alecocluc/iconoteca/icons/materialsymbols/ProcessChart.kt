package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ProcessChart: ImageVector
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
                moveTo(93f, 719f)
                quadTo(82f, 714f, 78.5f, 702.5f)
                quadTo(75f, 691f, 80f, 680f)
                lineTo(297f, 253f)
                quadTo(302f, 242f, 314f, 239f)
                quadTo(326f, 236f, 337f, 241f)
                quadTo(348f, 246f, 351.5f, 257.5f)
                quadTo(355f, 269f, 350f, 280f)
                lineTo(133f, 707f)
                quadTo(128f, 718f, 116f, 721f)
                quadTo(104f, 724f, 93f, 719f)
                close()
                moveTo(342.5f, 702.5f)
                quadTo(339f, 691f, 344f, 680f)
                lineTo(561f, 253f)
                quadTo(566f, 242f, 578f, 239f)
                quadTo(590f, 236f, 601f, 241f)
                quadTo(612f, 246f, 615.5f, 257.5f)
                quadTo(619f, 269f, 614f, 280f)
                lineTo(397f, 707f)
                quadTo(392f, 718f, 380f, 721f)
                quadTo(368f, 724f, 357f, 719f)
                quadTo(346f, 714f, 342.5f, 702.5f)
                close()
                moveTo(606.5f, 702.5f)
                quadTo(603f, 691f, 608f, 680f)
                lineTo(825f, 253f)
                quadTo(830f, 242f, 842f, 239f)
                quadTo(854f, 236f, 865f, 241f)
                quadTo(876f, 246f, 879.5f, 257.5f)
                quadTo(883f, 269f, 878f, 280f)
                lineTo(661f, 707f)
                quadTo(656f, 718f, 644f, 721f)
                quadTo(632f, 724f, 621f, 719f)
                quadTo(610f, 714f, 606.5f, 702.5f)
                close()
            }
        }.build()
        return _ProcessChart!!
    }

@Suppress("ObjectPropertyName")
private var _ProcessChart: ImageVector? = null
