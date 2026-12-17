package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Stethoscope: ImageVector
    get() {
        if (_Stethoscope != null) {
            return _Stethoscope!!
        }
        _Stethoscope = ImageVector.Builder(
            name = "Stethoscope",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(540f, 879f)
                quadTo(428f, 879f, 354f, 800.5f)
                quadTo(280f, 722f, 280f, 613f)
                lineTo(280f, 578f)
                quadTo(195f, 567f, 137.5f, 502.5f)
                quadTo(80f, 438f, 80f, 350f)
                lineTo(80f, 120f)
                lineTo(200f, 120f)
                lineTo(200f, 80f)
                lineTo(260f, 80f)
                lineTo(260f, 220f)
                lineTo(200f, 220f)
                lineTo(200f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 350f)
                quadTo(140f, 421f, 189.5f, 470.5f)
                quadTo(239f, 520f, 310f, 520f)
                quadTo(381f, 520f, 430.5f, 470.5f)
                quadTo(480f, 421f, 480f, 350f)
                lineTo(480f, 180f)
                lineTo(420f, 180f)
                lineTo(420f, 220f)
                lineTo(360f, 220f)
                lineTo(360f, 80f)
                lineTo(420f, 80f)
                lineTo(420f, 120f)
                lineTo(540f, 120f)
                lineTo(540f, 350f)
                quadTo(540f, 438f, 482.5f, 502.5f)
                quadTo(425f, 567f, 340f, 578f)
                lineTo(340f, 613f)
                quadTo(340f, 698f, 396.5f, 758.5f)
                quadTo(453f, 819f, 540f, 819f)
                quadTo(621f, 819f, 680.5f, 759f)
                quadTo(740f, 699f, 740f, 613f)
                lineTo(740f, 536f)
                quadTo(705f, 526f, 682.5f, 497f)
                quadTo(660f, 468f, 660f, 430f)
                quadTo(660f, 384f, 692f, 352f)
                quadTo(724f, 320f, 770f, 320f)
                quadTo(816f, 320f, 848f, 352f)
                quadTo(880f, 384f, 880f, 430f)
                quadTo(880f, 468f, 857.5f, 497f)
                quadTo(835f, 526f, 800f, 536f)
                lineTo(800f, 613f)
                quadTo(800f, 724f, 723.5f, 801.5f)
                quadTo(647f, 879f, 540f, 879f)
                close()
            }
        }.build()
        return _Stethoscope!!
    }

@Suppress("ObjectPropertyName")
private var _Stethoscope: ImageVector? = null
