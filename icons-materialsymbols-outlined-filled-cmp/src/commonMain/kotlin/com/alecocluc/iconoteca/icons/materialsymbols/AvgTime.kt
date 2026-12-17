package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AvgTime: ImageVector
    get() {
        if (_AvgTime != null) {
            return _AvgTime!!
        }
        _AvgTime = ImageVector.Builder(
            name = "AvgTime",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 100f)
                lineTo(360f, 40f)
                lineTo(600f, 40f)
                lineTo(600f, 100f)
                lineTo(360f, 100f)
                close()
                moveTo(400f, 613f)
                lineTo(347f, 506f)
                quadTo(343f, 498f, 335.5f, 494f)
                quadTo(328f, 490f, 320f, 490f)
                lineTo(121f, 490f)
                quadTo(132f, 350f, 235f, 254.5f)
                quadTo(338f, 159f, 480f, 159f)
                quadTo(547f, 159f, 605.5f, 181f)
                quadTo(664f, 203f, 710f, 243f)
                lineTo(761f, 192f)
                lineTo(804f, 235f)
                lineTo(753f, 286f)
                quadTo(785f, 322f, 809.5f, 372f)
                quadTo(834f, 422f, 839f, 490f)
                lineTo(659f, 490f)
                lineTo(587f, 346f)
                quadTo(579f, 329f, 560f, 329f)
                quadTo(541f, 329f, 533f, 346f)
                lineTo(400f, 613f)
                close()
                moveTo(235.5f, 784f)
                quadTo(133f, 689f, 121f, 550f)
                lineTo(301f, 550f)
                lineTo(373f, 694f)
                quadTo(381f, 711f, 400f, 711f)
                quadTo(419f, 711f, 427f, 694f)
                lineTo(560f, 427f)
                lineTo(613f, 534f)
                quadTo(617f, 542f, 624.5f, 546f)
                quadTo(632f, 550f, 640f, 550f)
                lineTo(839f, 550f)
                quadTo(827f, 689f, 724.5f, 784f)
                quadTo(622f, 879f, 480f, 879f)
                quadTo(338f, 879f, 235.5f, 784f)
                close()
            }
        }.build()
        return _AvgTime!!
    }

@Suppress("ObjectPropertyName")
private var _AvgTime: ImageVector? = null
