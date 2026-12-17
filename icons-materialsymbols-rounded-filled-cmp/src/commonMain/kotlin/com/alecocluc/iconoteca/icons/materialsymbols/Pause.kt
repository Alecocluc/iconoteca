package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Pause: ImageVector
    get() {
        if (_Pause != null) {
            return _Pause!!
        }
        _Pause = ImageVector.Builder(
            name = "Pause",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(615f, 760f)
                quadTo(590.25f, 760f, 572.63f, 742.37f)
                quadTo(555f, 724.75f, 555f, 700f)
                lineTo(555f, 260f)
                quadTo(555f, 235.25f, 572.63f, 217.62f)
                quadTo(590.25f, 200f, 615f, 200f)
                lineTo(670f, 200f)
                quadTo(694.75f, 200f, 712.38f, 217.62f)
                quadTo(730f, 235.25f, 730f, 260f)
                lineTo(730f, 700f)
                quadTo(730f, 724.75f, 712.38f, 742.37f)
                quadTo(694.75f, 760f, 670f, 760f)
                lineTo(615f, 760f)
                close()
                moveTo(290f, 760f)
                quadTo(265.25f, 760f, 247.63f, 742.37f)
                quadTo(230f, 724.75f, 230f, 700f)
                lineTo(230f, 260f)
                quadTo(230f, 235.25f, 247.63f, 217.62f)
                quadTo(265.25f, 200f, 290f, 200f)
                lineTo(345f, 200f)
                quadTo(369.75f, 200f, 387.38f, 217.62f)
                quadTo(405f, 235.25f, 405f, 260f)
                lineTo(405f, 700f)
                quadTo(405f, 724.75f, 387.38f, 742.37f)
                quadTo(369.75f, 760f, 345f, 760f)
                lineTo(290f, 760f)
                close()
            }
        }.build()
        return _Pause!!
    }

@Suppress("ObjectPropertyName")
private var _Pause: ImageVector? = null
