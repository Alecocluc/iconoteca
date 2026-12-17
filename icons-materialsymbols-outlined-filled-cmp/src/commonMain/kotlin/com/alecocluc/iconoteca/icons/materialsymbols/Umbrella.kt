package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Umbrella: ImageVector
    get() {
        if (_Umbrella != null) {
            return _Umbrella!!
        }
        _Umbrella = ImageVector.Builder(
            name = "Umbrella",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(463f, 875f)
                quadTo(455f, 870f, 451f, 860f)
                lineTo(240f, 257f)
                lineTo(374f, 288f)
                lineTo(450f, 242f)
                lineTo(450f, 126f)
                quadTo(450f, 91f, 476.5f, 65.5f)
                quadTo(503f, 40f, 540f, 40f)
                quadTo(578f, 40f, 604f, 65.5f)
                quadTo(630f, 91f, 630f, 126f)
                lineTo(630f, 140f)
                lineTo(570f, 140f)
                lineTo(570f, 126f)
                quadTo(570f, 113f, 561.5f, 105f)
                quadTo(553f, 97f, 540f, 97f)
                quadTo(528f, 97f, 519f, 106f)
                quadTo(510f, 115f, 510f, 126f)
                lineTo(510f, 242f)
                lineTo(586f, 288f)
                lineTo(720f, 257f)
                lineTo(509f, 859f)
                quadTo(505f, 870f, 497f, 875f)
                quadTo(489f, 880f, 480f, 880f)
                quadTo(471f, 880f, 463f, 875f)
                close()
                moveTo(510f, 676f)
                lineTo(627f, 340f)
                lineTo(572f, 352f)
                lineTo(510f, 312f)
                lineTo(510f, 676f)
                close()
                moveTo(450f, 676f)
                lineTo(450f, 312f)
                lineTo(388f, 353f)
                lineTo(332f, 339f)
                lineTo(450f, 676f)
                close()
            }
        }.build()
        return _Umbrella!!
    }

@Suppress("ObjectPropertyName")
private var _Umbrella: ImageVector? = null
