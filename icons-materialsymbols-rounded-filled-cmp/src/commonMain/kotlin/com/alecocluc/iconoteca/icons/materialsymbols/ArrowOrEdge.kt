package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowOrEdge: ImageVector
    get() {
        if (_ArrowOrEdge != null) {
            return _ArrowOrEdge!!
        }
        _ArrowOrEdge = ImageVector.Builder(
            name = "ArrowOrEdge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 725f)
                lineTo(270f, 440f)
                lineTo(100f, 440f)
                quadTo(75.25f, 440f, 57.63f, 422.37f)
                quadTo(40f, 404.75f, 40f, 380f)
                lineTo(40f, 150f)
                quadTo(40f, 137.25f, 48.68f, 128.62f)
                quadTo(57.35f, 120f, 70.18f, 120f)
                quadTo(83f, 120f, 91.5f, 128.62f)
                quadTo(100f, 137.25f, 100f, 150f)
                lineTo(100f, 380f)
                lineTo(270f, 380f)
                quadTo(294.75f, 380f, 312.38f, 397.62f)
                quadTo(330f, 415.25f, 330f, 440f)
                lineTo(330f, 725f)
                lineTo(383f, 673f)
                quadTo(392f, 665f, 404f, 664.5f)
                quadTo(416f, 664f, 425f, 672.61f)
                quadTo(434f, 682f, 434f, 694.1f)
                quadTo(434f, 706.2f, 425f, 715f)
                lineTo(321f, 819f)
                quadTo(312f, 828f, 300f, 828f)
                quadTo(288f, 828f, 279f, 819f)
                lineTo(175f, 715f)
                quadTo(166f, 706f, 166f, 694f)
                quadTo(166f, 682f, 175f, 673f)
                quadTo(184f, 664f, 196.5f, 664f)
                quadTo(209f, 664f, 218f, 673f)
                lineTo(270f, 725f)
                close()
                moveTo(689f, 725f)
                lineTo(742f, 673f)
                quadTo(751f, 665f, 763f, 664.5f)
                quadTo(775f, 664f, 784f, 672.61f)
                quadTo(793f, 682f, 793f, 694.1f)
                quadTo(793f, 706.2f, 784f, 715f)
                lineTo(680f, 819f)
                quadTo(671f, 828f, 659f, 828f)
                quadTo(647f, 828f, 638f, 819f)
                lineTo(534f, 715f)
                quadTo(525f, 706f, 525f, 694f)
                quadTo(525f, 682f, 534f, 673f)
                quadTo(543f, 664f, 555.5f, 664f)
                quadTo(568f, 664f, 577f, 673f)
                lineTo(629f, 725f)
                lineTo(629f, 440f)
                quadTo(629f, 415.25f, 646.63f, 397.62f)
                quadTo(664.25f, 380f, 689f, 380f)
                lineTo(860f, 380f)
                lineTo(860f, 150f)
                quadTo(860f, 137.25f, 868.68f, 128.62f)
                quadTo(877.35f, 120f, 890.18f, 120f)
                quadTo(903f, 120f, 911.5f, 128.62f)
                quadTo(920f, 137.25f, 920f, 150f)
                lineTo(920f, 380f)
                quadTo(920f, 404.75f, 902.38f, 422.37f)
                quadTo(884.75f, 440f, 860f, 440f)
                lineTo(689f, 440f)
                lineTo(689f, 725f)
                close()
            }
        }.build()
        return _ArrowOrEdge!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOrEdge: ImageVector? = null
