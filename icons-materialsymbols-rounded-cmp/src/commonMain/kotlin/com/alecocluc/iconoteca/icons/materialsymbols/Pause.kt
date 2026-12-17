package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Pause: ImageVector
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
                moveTo(585f, 760f)
                quadTo(560.25f, 760f, 542.63f, 742.37f)
                quadTo(525f, 724.75f, 525f, 700f)
                lineTo(525f, 260f)
                quadTo(525f, 235.25f, 542.63f, 217.62f)
                quadTo(560.25f, 200f, 585f, 200f)
                lineTo(700f, 200f)
                quadTo(724.75f, 200f, 742.38f, 217.62f)
                quadTo(760f, 235.25f, 760f, 260f)
                lineTo(760f, 700f)
                quadTo(760f, 724.75f, 742.38f, 742.37f)
                quadTo(724.75f, 760f, 700f, 760f)
                lineTo(585f, 760f)
                close()
                moveTo(260f, 760f)
                quadTo(235.25f, 760f, 217.63f, 742.37f)
                quadTo(200f, 724.75f, 200f, 700f)
                lineTo(200f, 260f)
                quadTo(200f, 235.25f, 217.63f, 217.62f)
                quadTo(235.25f, 200f, 260f, 200f)
                lineTo(375f, 200f)
                quadTo(399.75f, 200f, 417.38f, 217.62f)
                quadTo(435f, 235.25f, 435f, 260f)
                lineTo(435f, 700f)
                quadTo(435f, 724.75f, 417.38f, 742.37f)
                quadTo(399.75f, 760f, 375f, 760f)
                lineTo(260f, 760f)
                close()
                moveTo(585f, 700f)
                lineTo(700f, 700f)
                lineTo(700f, 260f)
                lineTo(585f, 260f)
                lineTo(585f, 700f)
                close()
                moveTo(260f, 700f)
                lineTo(375f, 700f)
                lineTo(375f, 260f)
                lineTo(260f, 260f)
                lineTo(260f, 700f)
                close()
                moveTo(260f, 260f)
                lineTo(260f, 700f)
                lineTo(260f, 260f)
                close()
                moveTo(585f, 260f)
                lineTo(585f, 700f)
                lineTo(585f, 260f)
                close()
            }
        }.build()
        return _Pause!!
    }

@Suppress("ObjectPropertyName")
private var _Pause: ImageVector? = null
