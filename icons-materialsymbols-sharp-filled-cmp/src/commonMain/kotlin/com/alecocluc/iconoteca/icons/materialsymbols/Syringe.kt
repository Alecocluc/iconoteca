package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Syringe: ImageVector
    get() {
        if (_Syringe != null) {
            return _Syringe!!
        }
        _Syringe = ImageVector.Builder(
            name = "Syringe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(275f, 272f)
                lineTo(218f, 214f)
                lineTo(171f, 261f)
                lineTo(129f, 220f)
                lineTo(265f, 82f)
                lineTo(306f, 126f)
                lineTo(260f, 173f)
                lineTo(317f, 230f)
                lineTo(465f, 83f)
                lineTo(506f, 124f)
                lineTo(452f, 180f)
                lineTo(538f, 265f)
                lineTo(404f, 399f)
                lineTo(446f, 440f)
                lineTo(579f, 307f)
                lineTo(665f, 392f)
                lineTo(531f, 525f)
                lineTo(573f, 568f)
                lineTo(706f, 433f)
                lineTo(834f, 560f)
                lineTo(741f, 653f)
                lineTo(913f, 825f)
                lineTo(829f, 825f)
                lineTo(699f, 695f)
                lineTo(606f, 788f)
                lineTo(226f, 406f)
                lineTo(171f, 461f)
                lineTo(129f, 418f)
                lineTo(275f, 272f)
                close()
            }
        }.build()
        return _Syringe!!
    }

@Suppress("ObjectPropertyName")
private var _Syringe: ImageVector? = null
