package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LegendToggle: ImageVector
    get() {
        if (_LegendToggle != null) {
            return _LegendToggle!!
        }
        _LegendToggle = ImageVector.Builder(
            name = "LegendToggle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 700f)
                lineTo(770f, 700f)
                quadTo(782.75f, 700f, 791.38f, 708.68f)
                quadTo(800f, 717.35f, 800f, 730.18f)
                quadTo(800f, 743f, 791.38f, 751.5f)
                quadTo(782.75f, 760f, 770f, 760f)
                lineTo(190f, 760f)
                quadTo(177.25f, 760f, 168.63f, 751.32f)
                quadTo(160f, 742.65f, 160f, 729.82f)
                quadTo(160f, 717f, 168.63f, 708.5f)
                quadTo(177.25f, 700f, 190f, 700f)
                close()
                moveTo(190f, 530f)
                lineTo(770f, 530f)
                quadTo(782.75f, 530f, 791.38f, 538.68f)
                quadTo(800f, 547.35f, 800f, 560.18f)
                quadTo(800f, 573f, 791.38f, 581.5f)
                quadTo(782.75f, 590f, 770f, 590f)
                lineTo(190f, 590f)
                quadTo(177.25f, 590f, 168.63f, 581.32f)
                quadTo(160f, 572.65f, 160f, 559.82f)
                quadTo(160f, 547f, 168.63f, 538.5f)
                quadTo(177.25f, 530f, 190f, 530f)
                close()
                moveTo(175f, 336f)
                lineTo(366f, 220f)
                quadTo(381f, 211f, 399.5f, 211.5f)
                quadTo(418f, 212f, 432f, 223f)
                lineTo(600f, 342f)
                lineTo(752f, 234f)
                quadTo(767f, 223f, 783.5f, 231.25f)
                quadTo(800f, 239.5f, 800f, 259.14f)
                quadTo(800f, 267f, 796.5f, 273f)
                quadTo(793f, 279f, 787f, 284f)
                lineTo(635f, 392f)
                quadTo(619f, 403f, 600f, 402.5f)
                quadTo(581f, 402f, 565f, 391f)
                lineTo(397f, 272f)
                lineTo(206f, 388f)
                quadTo(191f, 397f, 175.5f, 388.32f)
                quadTo(160f, 379.65f, 160f, 362.3f)
                quadTo(160f, 354f, 164f, 347.5f)
                quadTo(168f, 341f, 175f, 336f)
                close()
            }
        }.build()
        return _LegendToggle!!
    }

@Suppress("ObjectPropertyName")
private var _LegendToggle: ImageVector? = null
