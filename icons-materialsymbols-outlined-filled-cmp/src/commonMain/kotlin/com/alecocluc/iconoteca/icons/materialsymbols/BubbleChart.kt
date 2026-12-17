package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BubbleChart: ImageVector
    get() {
        if (_BubbleChart != null) {
            return _BubbleChart!!
        }
        _BubbleChart = ImageVector.Builder(
            name = "BubbleChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(507f, 807.88f)
                quadTo(475f, 775.76f, 475f, 729.88f)
                quadTo(475f, 684f, 507.12f, 652f)
                quadTo(539.24f, 620f, 585.12f, 620f)
                quadTo(631f, 620f, 663f, 652.12f)
                quadTo(695f, 684.24f, 695f, 730.12f)
                quadTo(695f, 776f, 662.88f, 808f)
                quadTo(630.76f, 840f, 584.88f, 840f)
                quadTo(539f, 840f, 507f, 807.88f)
                close()
                moveTo(512.5f, 487.44f)
                quadTo(450f, 424.87f, 450f, 334.94f)
                quadTo(450f, 245f, 512.56f, 182.5f)
                quadTo(575.13f, 120f, 665.06f, 120f)
                quadTo(755f, 120f, 817.5f, 182.56f)
                quadTo(880f, 245.13f, 880f, 335.06f)
                quadTo(880f, 425f, 817.44f, 487.5f)
                quadTo(754.87f, 550f, 664.94f, 550f)
                quadTo(575f, 550f, 512.5f, 487.44f)
                close()
                moveTo(275f, 723f)
                quadTo(210f, 723f, 165f, 678f)
                quadTo(120f, 633f, 120f, 568f)
                quadTo(120f, 503f, 165f, 458f)
                quadTo(210f, 413f, 275f, 413f)
                quadTo(340f, 413f, 385f, 458f)
                quadTo(430f, 503f, 430f, 568f)
                quadTo(430f, 633f, 385f, 678f)
                quadTo(340f, 723f, 275f, 723f)
                close()
            }
        }.build()
        return _BubbleChart!!
    }

@Suppress("ObjectPropertyName")
private var _BubbleChart: ImageVector? = null
