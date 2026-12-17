package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SecurityKey: ImageVector
    get() {
        if (_SecurityKey != null) {
            return _SecurityKey!!
        }
        _SecurityKey = ImageVector.Builder(
            name = "SecurityKey",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(324f, 920f)
                lineTo(324f, 715f)
                lineTo(240f, 715f)
                lineTo(240f, 40f)
                lineTo(720f, 40f)
                lineTo(720f, 715f)
                lineTo(636f, 715f)
                lineTo(636f, 920f)
                lineTo(324f, 920f)
                close()
                moveTo(480f, 491f)
                quadTo(527.5f, 491f, 560.75f, 457.75f)
                quadTo(594f, 424.5f, 594f, 377f)
                quadTo(594f, 329.5f, 560.75f, 296.25f)
                quadTo(527.5f, 263f, 480f, 263f)
                quadTo(432.5f, 263f, 399.25f, 296.25f)
                quadTo(366f, 329.5f, 366f, 377f)
                quadTo(366f, 424.5f, 399.25f, 457.75f)
                quadTo(432.5f, 491f, 480f, 491f)
                close()
                moveTo(384f, 860f)
                lineTo(576f, 860f)
                lineTo(576f, 715f)
                lineTo(384f, 715f)
                lineTo(384f, 860f)
                close()
                moveTo(300f, 655f)
                lineTo(660f, 655f)
                lineTo(660f, 100f)
                lineTo(300f, 100f)
                lineTo(300f, 655f)
                close()
                moveTo(479.96f, 431f)
                quadTo(457f, 431f, 441.5f, 415.46f)
                quadTo(426f, 399.93f, 426f, 376.96f)
                quadTo(426f, 354f, 441.54f, 338.5f)
                quadTo(457.07f, 323f, 480.04f, 323f)
                quadTo(503f, 323f, 518.5f, 338.54f)
                quadTo(534f, 354.07f, 534f, 377.04f)
                quadTo(534f, 400f, 518.46f, 415.5f)
                quadTo(502.93f, 431f, 479.96f, 431f)
                close()
                moveTo(300f, 655f)
                lineTo(660f, 655f)
                lineTo(300f, 655f)
                close()
            }
        }.build()
        return _SecurityKey!!
    }

@Suppress("ObjectPropertyName")
private var _SecurityKey: ImageVector? = null
