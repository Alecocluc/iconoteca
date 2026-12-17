package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.GppBad: ImageVector
    get() {
        if (_GppBad != null) {
            return _GppBad!!
        }
        _GppBad = ImageVector.Builder(
            name = "GppBad",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 515f)
                lineTo(552f, 584f)
                quadTo(561f, 593f, 574f, 593f)
                quadTo(587f, 593f, 596f, 584f)
                quadTo(606f, 574f, 606f, 561f)
                quadTo(606f, 548f, 596f, 539f)
                lineTo(526f, 470f)
                lineTo(596f, 400f)
                quadTo(606f, 391f, 606f, 378f)
                quadTo(606f, 365f, 596f, 355f)
                quadTo(587f, 346f, 574f, 346f)
                quadTo(561f, 346f, 552f, 355f)
                lineTo(480f, 424f)
                lineTo(408f, 355f)
                quadTo(399f, 346f, 386.5f, 345.5f)
                quadTo(374f, 345f, 364f, 355f)
                quadTo(355f, 364f, 354.5f, 377.5f)
                quadTo(354f, 391f, 364f, 400f)
                lineTo(434f, 470f)
                lineTo(364f, 539f)
                quadTo(354f, 548f, 354f, 561f)
                quadTo(354f, 574f, 364f, 584f)
                quadTo(373f, 593f, 386f, 593f)
                quadTo(399f, 593f, 408f, 584f)
                lineTo(480f, 515f)
                close()
                moveTo(470.5f, 875f)
                quadTo(466f, 874f, 461f, 872f)
                quadTo(322f, 825f, 241f, 703.5f)
                quadTo(160f, 582f, 160f, 437f)
                lineTo(160f, 241f)
                quadTo(160f, 222f, 171f, 206.5f)
                quadTo(182f, 191f, 199f, 184f)
                lineTo(459f, 87f)
                quadTo(470f, 83f, 480f, 83f)
                quadTo(490f, 83f, 501f, 87f)
                lineTo(761f, 184f)
                quadTo(778f, 191f, 789f, 206.5f)
                quadTo(800f, 222f, 800f, 241f)
                lineTo(800f, 437f)
                quadTo(800f, 582f, 719f, 703.5f)
                quadTo(638f, 825f, 499f, 872f)
                quadTo(494f, 874f, 489.5f, 875f)
                quadTo(485f, 876f, 480f, 876f)
                quadTo(475f, 876f, 470.5f, 875f)
                close()
            }
        }.build()
        return _GppBad!!
    }

@Suppress("ObjectPropertyName")
private var _GppBad: ImageVector? = null
