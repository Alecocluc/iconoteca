package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ExpandContent: ImageVector
    get() {
        if (_ExpandContent != null) {
            return _ExpandContent!!
        }
        _ExpandContent = ImageVector.Builder(
            name = "ExpandContent",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 700f)
                lineTo(410f, 700f)
                quadTo(422.75f, 700f, 431.38f, 708.68f)
                quadTo(440f, 717.35f, 440f, 730.18f)
                quadTo(440f, 743f, 431.38f, 751.5f)
                quadTo(422.75f, 760f, 410f, 760f)
                lineTo(230f, 760f)
                quadTo(217.25f, 760f, 208.63f, 751.37f)
                quadTo(200f, 742.75f, 200f, 730f)
                lineTo(200f, 550f)
                quadTo(200f, 537.25f, 208.68f, 528.62f)
                quadTo(217.35f, 520f, 230.18f, 520f)
                quadTo(243f, 520f, 251.5f, 528.62f)
                quadTo(260f, 537.25f, 260f, 550f)
                lineTo(260f, 700f)
                close()
                moveTo(700f, 260f)
                lineTo(550f, 260f)
                quadTo(537.25f, 260f, 528.63f, 251.32f)
                quadTo(520f, 242.65f, 520f, 229.82f)
                quadTo(520f, 217f, 528.63f, 208.5f)
                quadTo(537.25f, 200f, 550f, 200f)
                lineTo(730f, 200f)
                quadTo(742.75f, 200f, 751.38f, 208.62f)
                quadTo(760f, 217.25f, 760f, 230f)
                lineTo(760f, 410f)
                quadTo(760f, 422.75f, 751.32f, 431.37f)
                quadTo(742.65f, 440f, 729.82f, 440f)
                quadTo(717f, 440f, 708.5f, 431.37f)
                quadTo(700f, 422.75f, 700f, 410f)
                lineTo(700f, 260f)
                close()
            }
        }.build()
        return _ExpandContent!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandContent: ImageVector? = null
