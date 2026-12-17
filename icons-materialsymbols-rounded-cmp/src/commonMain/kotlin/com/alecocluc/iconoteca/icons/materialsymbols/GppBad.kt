package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.GppBad: ImageVector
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
                moveTo(480f, 524f)
                lineTo(552f, 593f)
                quadTo(561f, 602f, 574f, 602f)
                quadTo(587f, 602f, 596f, 593f)
                quadTo(606f, 583f, 606f, 570f)
                quadTo(606f, 557f, 596f, 548f)
                lineTo(526f, 479f)
                lineTo(596f, 409f)
                quadTo(606f, 400f, 606f, 387f)
                quadTo(606f, 374f, 596f, 364f)
                quadTo(587f, 355f, 574f, 355f)
                quadTo(561f, 355f, 552f, 364f)
                lineTo(480f, 433f)
                lineTo(408f, 364f)
                quadTo(399f, 355f, 386.5f, 354.5f)
                quadTo(374f, 354f, 364f, 364f)
                quadTo(355f, 373f, 354.5f, 386.5f)
                quadTo(354f, 400f, 364f, 409f)
                lineTo(434f, 479f)
                lineTo(364f, 548f)
                quadTo(354f, 557f, 354f, 570f)
                quadTo(354f, 583f, 364f, 593f)
                quadTo(373f, 602f, 386f, 602f)
                quadTo(399f, 602f, 408f, 593f)
                lineTo(480f, 524f)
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
                moveTo(480f, 817f)
                quadTo(595f, 779f, 667.5f, 673.5f)
                quadTo(740f, 568f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _GppBad!!
    }

@Suppress("ObjectPropertyName")
private var _GppBad: ImageVector? = null
