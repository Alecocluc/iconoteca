package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PersonOff: ImageVector
    get() {
        if (_PersonOff != null) {
            return _PersonOff!!
        }
        _PersonOff = ImageVector.Builder(
            name = "PersonOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(792f, 877f)
                lineTo(714f, 800f)
                lineTo(220f, 800f)
                quadTo(195f, 800f, 177.5f, 782.5f)
                quadTo(160f, 765f, 160f, 740f)
                lineTo(160f, 706f)
                quadTo(160f, 668f, 179f, 641f)
                quadTo(198f, 614f, 228f, 600f)
                quadTo(288f, 573f, 343.5f, 558f)
                quadTo(399f, 543f, 455f, 541f)
                lineTo(82f, 168f)
                quadTo(73f, 159f, 73.5f, 146.5f)
                quadTo(74f, 134f, 83f, 125f)
                quadTo(92f, 116f, 104.5f, 116f)
                quadTo(117f, 116f, 126f, 125f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 835f, 877f)
                quadTo(826f, 886f, 813.5f, 886f)
                quadTo(801f, 886f, 792f, 877f)
                close()
                moveTo(220f, 740f)
                lineTo(654f, 740f)
                lineTo(515f, 601f)
                quadTo(507f, 600f, 498f, 600f)
                lineTo(480f, 600f)
                quadTo(423f, 600f, 369f, 611.5f)
                quadTo(315f, 623f, 252f, 654f)
                quadTo(238f, 661f, 229f, 675.5f)
                quadTo(220f, 690f, 220f, 706f)
                lineTo(220f, 740f)
                close()
                moveTo(731f, 600f)
                quadTo(762f, 614f, 781f, 641f)
                quadTo(800f, 668f, 800f, 706f)
                lineTo(800f, 714f)
                lineTo(657f, 571f)
                quadTo(675f, 577f, 693.5f, 584.5f)
                quadTo(712f, 592f, 731f, 600f)
                close()
                moveTo(550f, 464f)
                lineTo(502f, 416f)
                quadTo(532f, 409f, 551f, 385f)
                quadTo(570f, 361f, 570f, 329f)
                quadTo(570f, 291f, 544f, 265f)
                quadTo(518f, 239f, 480f, 239f)
                quadTo(448f, 239f, 424f, 258f)
                quadTo(400f, 277f, 393f, 307f)
                lineTo(345f, 259f)
                quadTo(364f, 221f, 400.5f, 200f)
                quadTo(437f, 179f, 480f, 179f)
                quadTo(543f, 179f, 586.5f, 222.5f)
                quadTo(630f, 266f, 630f, 329f)
                quadTo(630f, 372f, 609f, 408.5f)
                quadTo(588f, 445f, 550f, 464f)
                close()
                moveTo(654f, 740f)
                lineTo(220f, 740f)
                lineTo(654f, 740f)
                close()
                moveTo(448f, 361f)
                close()
            }
        }.build()
        return _PersonOff!!
    }

@Suppress("ObjectPropertyName")
private var _PersonOff: ImageVector? = null
