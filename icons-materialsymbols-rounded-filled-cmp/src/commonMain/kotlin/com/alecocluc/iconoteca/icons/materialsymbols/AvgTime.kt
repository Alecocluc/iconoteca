package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AvgTime: ImageVector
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
                moveTo(390f, 100f)
                quadTo(378f, 100f, 369f, 91.5f)
                quadTo(360f, 83f, 360f, 70f)
                quadTo(360f, 57f, 368.5f, 48.5f)
                quadTo(377f, 40f, 390f, 40f)
                lineTo(570f, 40f)
                quadTo(583f, 40f, 591.5f, 48.5f)
                quadTo(600f, 57f, 600f, 70f)
                quadTo(600f, 83f, 591.5f, 91.5f)
                quadTo(583f, 100f, 570f, 100f)
                lineTo(390f, 100f)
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
                lineTo(740f, 213f)
                quadTo(749f, 204f, 761.5f, 204f)
                quadTo(774f, 204f, 783f, 213f)
                quadTo(792f, 222f, 792f, 234.5f)
                quadTo(792f, 247f, 783f, 256f)
                lineTo(753f, 286f)
                quadTo(785f, 322f, 809.5f, 372f)
                quadTo(834f, 422f, 839f, 490f)
                lineTo(659f, 490f)
                lineTo(587f, 346f)
                quadTo(579f, 329f, 560f, 329f)
                quadTo(541f, 329f, 533f, 346f)
                lineTo(400f, 613f)
                close()
                moveTo(480f, 879f)
                quadTo(338f, 879f, 235.5f, 784f)
                quadTo(133f, 689f, 121f, 550f)
                lineTo(301f, 550f)
                lineTo(373f, 694f)
                quadTo(381f, 711f, 400f, 711f)
                quadTo(419f, 711f, 427f, 694f)
                lineTo(560f, 427f)
                lineTo(613f, 533f)
                quadTo(617f, 541f, 624.5f, 545.5f)
                quadTo(632f, 550f, 640f, 550f)
                lineTo(839f, 550f)
                quadTo(827f, 689f, 724.5f, 784f)
                quadTo(622f, 879f, 480f, 879f)
                close()
            }
        }.build()
        return _AvgTime!!
    }

@Suppress("ObjectPropertyName")
private var _AvgTime: ImageVector? = null
