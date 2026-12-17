package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RememberMe: ImageVector
    get() {
        if (_RememberMe != null) {
            return _RememberMe!!
        }
        _RememberMe = ImageVector.Builder(
            name = "RememberMe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 920f)
                quadTo(235.25f, 920f, 217.63f, 902.37f)
                quadTo(200f, 884.75f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 75.25f, 217.63f, 57.62f)
                quadTo(235.25f, 40f, 260f, 40f)
                lineTo(700f, 40f)
                quadTo(724.75f, 40f, 742.38f, 57.62f)
                quadTo(760f, 75.25f, 760f, 100f)
                lineTo(760f, 860f)
                quadTo(760f, 884.75f, 742.38f, 902.37f)
                quadTo(724.75f, 920f, 700f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(480f, 600f)
                quadTo(540f, 600f, 595.5f, 615.5f)
                quadTo(651f, 631f, 700f, 658f)
                lineTo(700f, 190f)
                lineTo(260f, 190f)
                lineTo(260f, 658f)
                quadTo(310f, 631f, 365f, 615.5f)
                quadTo(420f, 600f, 480f, 600f)
                close()
                moveTo(399f, 503.24f)
                quadTo(365f, 469.47f, 365f, 421.24f)
                quadTo(365f, 373f, 398.76f, 339f)
                quadTo(432.53f, 305f, 480.76f, 305f)
                quadTo(529f, 305f, 563f, 338.76f)
                quadTo(597f, 372.53f, 597f, 420.76f)
                quadTo(597f, 469f, 563.24f, 503f)
                quadTo(529.47f, 537f, 481.24f, 537f)
                quadTo(433f, 537f, 399f, 503.24f)
                close()
            }
        }.build()
        return _RememberMe!!
    }

@Suppress("ObjectPropertyName")
private var _RememberMe: ImageVector? = null
