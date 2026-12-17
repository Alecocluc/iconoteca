package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.StackedLineChart: ImageVector
    get() {
        if (_StackedLineChart != null) {
            return _StackedLineChart!!
        }
        _StackedLineChart = ImageVector.Builder(
            name = "StackedLineChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(117f, 806f)
                lineTo(351f, 572f)
                quadTo(368f, 555f, 393.5f, 554.5f)
                quadTo(419f, 554f, 436f, 572f)
                lineTo(554f, 690f)
                lineTo(832f, 378f)
                quadTo(840f, 369f, 852.5f, 368f)
                quadTo(865f, 367f, 873.87f, 375.87f)
                quadTo(882f, 384f, 882.5f, 395.9f)
                quadTo(883f, 407.79f, 875f, 417f)
                lineTo(596f, 732f)
                quadTo(579f, 752f, 553f, 752.5f)
                quadTo(527f, 753f, 509f, 735f)
                lineTo(394f, 621f)
                lineTo(163f, 852f)
                quadTo(153.04f, 862f, 140.02f, 862f)
                quadTo(127f, 862f, 117f, 852.03f)
                quadTo(107f, 842.07f, 107f, 829.03f)
                quadTo(107f, 816f, 117f, 806f)
                close()
                moveTo(117f, 537f)
                lineTo(351f, 303f)
                quadTo(368f, 286f, 393.5f, 285.5f)
                quadTo(419f, 285f, 436f, 303f)
                lineTo(554f, 421f)
                lineTo(832f, 109f)
                quadTo(840f, 100f, 852.5f, 99f)
                quadTo(865f, 98f, 873.87f, 106.87f)
                quadTo(882f, 115f, 882.5f, 126.9f)
                quadTo(883f, 138.79f, 875f, 148f)
                lineTo(596f, 463f)
                quadTo(579f, 483f, 553f, 483.5f)
                quadTo(527f, 484f, 509f, 466f)
                lineTo(394f, 352f)
                lineTo(163f, 583f)
                quadTo(153.04f, 593f, 140.02f, 593f)
                quadTo(127f, 593f, 117f, 583.03f)
                quadTo(107f, 573.07f, 107f, 560.03f)
                quadTo(107f, 547f, 117f, 537f)
                close()
            }
        }.build()
        return _StackedLineChart!!
    }

@Suppress("ObjectPropertyName")
private var _StackedLineChart: ImageVector? = null
