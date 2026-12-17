package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Train: ImageVector
    get() {
        if (_Train != null) {
            return _Train!!
        }
        _Train = ImageVector.Builder(
            name = "Train",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 620f)
                lineTo(160f, 240f)
                quadTo(160f, 199f, 179f, 168.5f)
                quadTo(198f, 138f, 237.5f, 118.5f)
                quadTo(277f, 99f, 337.5f, 89.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(566f, 80f, 626.5f, 89f)
                quadTo(687f, 98f, 725.5f, 117.5f)
                quadTo(764f, 137f, 782f, 167f)
                quadTo(800f, 197f, 800f, 240f)
                lineTo(800f, 620f)
                quadTo(800f, 679f, 759.5f, 719.5f)
                quadTo(719f, 760f, 660f, 760f)
                lineTo(686f, 786f)
                quadTo(701f, 801f, 693f, 820.5f)
                quadTo(685f, 840f, 663f, 840f)
                quadTo(657f, 840f, 651.5f, 838f)
                quadTo(646f, 836f, 641f, 831f)
                lineTo(570f, 760f)
                lineTo(390f, 760f)
                lineTo(319f, 831f)
                quadTo(314f, 836f, 308.5f, 838f)
                quadTo(303f, 840f, 297f, 840f)
                quadTo(276f, 840f, 267.5f, 820.5f)
                quadTo(259f, 801f, 274f, 786f)
                lineTo(300f, 760f)
                quadTo(241f, 760f, 200.5f, 719.5f)
                quadTo(160f, 679f, 160f, 620f)
                close()
                moveTo(480f, 140f)
                quadTo(360f, 140f, 307f, 155.5f)
                quadTo(254f, 171f, 231f, 200f)
                lineTo(732f, 200f)
                quadTo(714f, 173f, 655.5f, 156.5f)
                quadTo(597f, 140f, 480f, 140f)
                close()
                moveTo(220f, 415f)
                lineTo(454f, 415f)
                lineTo(454f, 260f)
                lineTo(220f, 260f)
                lineTo(220f, 415f)
                close()
                moveTo(660f, 475f)
                lineTo(220f, 475f)
                lineTo(740f, 475f)
                lineTo(660f, 475f)
                close()
                moveTo(514f, 415f)
                lineTo(740f, 415f)
                lineTo(740f, 260f)
                lineTo(514f, 260f)
                lineTo(514f, 415f)
                close()
                moveTo(374f, 629f)
                quadTo(390f, 613f, 390f, 590f)
                quadTo(390f, 567f, 374f, 551f)
                quadTo(358f, 535f, 335f, 535f)
                quadTo(312f, 535f, 296f, 551f)
                quadTo(280f, 567f, 280f, 590f)
                quadTo(280f, 613f, 296f, 629f)
                quadTo(312f, 645f, 335f, 645f)
                quadTo(358f, 645f, 374f, 629f)
                close()
                moveTo(664f, 629f)
                quadTo(680f, 613f, 680f, 590f)
                quadTo(680f, 567f, 664f, 551f)
                quadTo(648f, 535f, 625f, 535f)
                quadTo(602f, 535f, 586f, 551f)
                quadTo(570f, 567f, 570f, 590f)
                quadTo(570f, 613f, 586f, 629f)
                quadTo(602f, 645f, 625f, 645f)
                quadTo(648f, 645f, 664f, 629f)
                close()
                moveTo(300f, 705f)
                lineTo(660f, 705f)
                quadTo(694f, 705f, 717f, 680f)
                quadTo(740f, 655f, 740f, 620f)
                lineTo(740f, 475f)
                lineTo(220f, 475f)
                lineTo(220f, 620f)
                quadTo(220f, 655f, 243f, 680f)
                quadTo(266f, 705f, 300f, 705f)
                close()
                moveTo(480f, 200f)
                lineTo(732f, 200f)
                lineTo(231f, 200f)
                lineTo(480f, 200f)
                close()
            }
        }.build()
        return _Train!!
    }

@Suppress("ObjectPropertyName")
private var _Train: ImageVector? = null
