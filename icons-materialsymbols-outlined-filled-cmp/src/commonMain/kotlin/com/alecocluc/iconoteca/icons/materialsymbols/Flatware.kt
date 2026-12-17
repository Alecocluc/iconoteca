package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Flatware: ImageVector
    get() {
        if (_Flatware != null) {
            return _Flatware!!
        }
        _Flatware = ImageVector.Builder(
            name = "Flatware",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 840f)
                lineTo(200f, 429f)
                quadTo(167f, 429f, 143.5f, 405.5f)
                quadTo(120f, 382f, 120f, 349f)
                lineTo(120f, 143f)
                quadTo(120f, 134f, 127f, 127f)
                quadTo(134f, 120f, 143f, 120f)
                quadTo(152f, 120f, 159.5f, 127f)
                quadTo(167f, 134f, 167f, 143f)
                lineTo(167f, 285f)
                lineTo(207f, 285f)
                lineTo(207f, 143f)
                quadTo(207f, 134f, 214f, 127f)
                quadTo(221f, 120f, 230f, 120f)
                quadTo(239f, 120f, 246f, 127f)
                quadTo(253f, 134f, 253f, 143f)
                lineTo(253f, 285f)
                lineTo(293f, 285f)
                lineTo(293f, 143f)
                quadTo(293f, 134f, 300.5f, 127f)
                quadTo(308f, 120f, 317f, 120f)
                quadTo(326f, 120f, 333f, 127f)
                quadTo(340f, 134f, 340f, 143f)
                lineTo(340f, 349f)
                quadTo(340f, 382f, 316.5f, 405.5f)
                quadTo(293f, 429f, 260f, 429f)
                lineTo(260f, 840f)
                lineTo(200f, 840f)
                close()
                moveTo(480f, 840f)
                lineTo(480f, 427f)
                quadTo(439f, 404f, 418f, 365f)
                quadTo(397f, 326f, 397f, 275f)
                quadTo(397f, 215f, 427.5f, 167.5f)
                quadTo(458f, 120f, 511f, 120f)
                quadTo(564f, 120f, 594.5f, 167.5f)
                quadTo(625f, 215f, 625f, 275f)
                quadTo(625f, 326f, 603f, 365f)
                quadTo(581f, 404f, 540f, 427f)
                lineTo(540f, 840f)
                lineTo(480f, 840f)
                close()
                moveTo(694f, 840f)
                lineTo(694f, 120f)
                quadTo(752f, 125f, 796f, 165.5f)
                quadTo(840f, 206f, 840f, 266f)
                lineTo(840f, 510f)
                lineTo(754f, 510f)
                lineTo(754f, 840f)
                lineTo(694f, 840f)
                close()
            }
        }.build()
        return _Flatware!!
    }

@Suppress("ObjectPropertyName")
private var _Flatware: ImageVector? = null
