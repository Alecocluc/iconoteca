package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Thermostat: ImageVector
    get() {
        if (_Thermostat != null) {
            return _Thermostat!!
        }
        _Thermostat = ImageVector.Builder(
            name = "Thermostat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(553f, 380f)
                quadTo(540.25f, 380f, 531.63f, 371.32f)
                quadTo(523f, 362.65f, 523f, 349.82f)
                quadTo(523f, 337f, 531.63f, 328.5f)
                quadTo(540.25f, 320f, 553f, 320f)
                lineTo(723f, 320f)
                quadTo(735.75f, 320f, 744.38f, 328.68f)
                quadTo(753f, 337.35f, 753f, 350.18f)
                quadTo(753f, 363f, 744.38f, 371.5f)
                quadTo(735.75f, 380f, 723f, 380f)
                lineTo(553f, 380f)
                close()
                moveTo(553f, 260f)
                quadTo(540.25f, 260f, 531.63f, 251.32f)
                quadTo(523f, 242.65f, 523f, 229.82f)
                quadTo(523f, 217f, 531.63f, 208.5f)
                quadTo(540.25f, 200f, 553f, 200f)
                lineTo(813f, 200f)
                quadTo(825.75f, 200f, 834.38f, 208.68f)
                quadTo(843f, 217.35f, 843f, 230.18f)
                quadTo(843f, 243f, 834.38f, 251.5f)
                quadTo(825.75f, 260f, 813f, 260f)
                lineTo(553f, 260f)
                close()
                moveTo(167f, 785.76f)
                quadTo(114f, 732.53f, 114f, 657f)
                quadTo(114f, 609f, 138f, 566.5f)
                quadTo(162f, 524f, 204f, 498f)
                lineTo(204f, 212f)
                quadTo(204f, 173.67f, 230.76f, 146.83f)
                quadTo(257.53f, 120f, 295.76f, 120f)
                quadTo(334f, 120f, 361f, 146.83f)
                quadTo(388f, 173.67f, 388f, 212f)
                lineTo(388f, 498f)
                quadTo(430f, 524f, 454f, 566.5f)
                quadTo(478f, 609f, 478f, 657f)
                quadTo(478f, 732.53f, 425f, 785.76f)
                quadTo(372f, 839f, 296f, 839f)
                quadTo(220f, 839f, 167f, 785.76f)
                close()
                moveTo(174f, 657f)
                lineTo(418f, 657f)
                quadTo(418f, 617f, 399f, 585.5f)
                quadTo(380f, 554f, 348f, 540f)
                lineTo(328f, 531f)
                lineTo(328f, 212f)
                quadTo(328f, 198.4f, 318.8f, 189.2f)
                quadTo(309.6f, 180f, 296f, 180f)
                quadTo(282.4f, 180f, 273.2f, 189.2f)
                quadTo(264f, 198.4f, 264f, 212f)
                lineTo(264f, 531f)
                lineTo(244f, 540f)
                quadTo(212f, 554f, 193f, 586f)
                quadTo(174f, 618f, 174f, 657f)
                close()
            }
        }.build()
        return _Thermostat!!
    }

@Suppress("ObjectPropertyName")
private var _Thermostat: ImageVector? = null
