package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileLoupe: ImageVector
    get() {
        if (_MobileLoupe != null) {
            return _MobileLoupe!!
        }
        _MobileLoupe = ImageVector.Builder(
            name = "MobileLoupe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 352f)
                lineTo(260f, 350f)
                lineTo(260f, 860f)
                close()
                moveTo(500f, 231f)
                quadTo(509f, 222f, 509f, 210f)
                quadTo(509f, 198f, 500f, 189f)
                quadTo(491f, 180f, 479f, 180f)
                quadTo(467f, 180f, 458f, 189f)
                quadTo(449f, 198f, 449f, 210f)
                quadTo(449f, 222f, 458f, 231f)
                quadTo(467f, 240f, 479f, 240f)
                quadTo(491f, 240f, 500f, 231f)
                close()
                moveTo(491f, 920f)
                lineTo(200f, 920f)
                lineTo(200f, 40f)
                lineTo(758f, 40f)
                lineTo(758f, 366f)
                quadTo(744f, 361f, 729.05f, 357.5f)
                quadTo(714.1f, 354f, 698f, 352f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                lineTo(423f, 860f)
                quadTo(438f, 877f, 454.5f, 892f)
                quadTo(471f, 907f, 491f, 920f)
                close()
                moveTo(659.96f, 910f)
                quadTo(555.14f, 910f, 481.57f, 836.5f)
                quadTo(408f, 763f, 410f, 657f)
                quadTo(411.93f, 556.66f, 484.29f, 484.29f)
                quadTo(556.66f, 411.93f, 657f, 410f)
                quadTo(763f, 408f, 836.5f, 481.57f)
                quadTo(910f, 555.14f, 910f, 659.96f)
                lineTo(910f, 910f)
                lineTo(659.96f, 910f)
                close()
                moveTo(794.5f, 794.62f)
                quadTo(850f, 739.24f, 850f, 660.12f)
                quadTo(850f, 581f, 794.62f, 525.5f)
                quadTo(739.24f, 470f, 660.12f, 470f)
                quadTo(581f, 470f, 525.5f, 525.38f)
                quadTo(470f, 580.76f, 470f, 659.88f)
                quadTo(470f, 739f, 525.38f, 794.5f)
                quadTo(580.76f, 850f, 659.88f, 850f)
                quadTo(739f, 850f, 794.5f, 794.62f)
                close()
                moveTo(640f, 770f)
                lineTo(640f, 680f)
                lineTo(555f, 680f)
                lineTo(555f, 640f)
                lineTo(640f, 640f)
                lineTo(640f, 550f)
                lineTo(680f, 550f)
                lineTo(680f, 640f)
                lineTo(765f, 640f)
                lineTo(765f, 680f)
                lineTo(680f, 680f)
                lineTo(680f, 770f)
                lineTo(640f, 770f)
                close()
            }
        }.build()
        return _MobileLoupe!!
    }

@Suppress("ObjectPropertyName")
private var _MobileLoupe: ImageVector? = null
