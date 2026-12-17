package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CollapseContent: ImageVector
    get() {
        if (_CollapseContent != null) {
            return _CollapseContent!!
        }
        _CollapseContent = ImageVector.Builder(
            name = "CollapseContent",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 580f)
                lineTo(230f, 580f)
                quadTo(217.25f, 580f, 208.63f, 571.32f)
                quadTo(200f, 562.65f, 200f, 549.82f)
                quadTo(200f, 537f, 208.63f, 528.5f)
                quadTo(217.25f, 520f, 230f, 520f)
                lineTo(410f, 520f)
                quadTo(422.75f, 520f, 431.38f, 528.62f)
                quadTo(440f, 537.25f, 440f, 550f)
                lineTo(440f, 730f)
                quadTo(440f, 742.75f, 431.32f, 751.37f)
                quadTo(422.65f, 760f, 409.82f, 760f)
                quadTo(397f, 760f, 388.5f, 751.37f)
                quadTo(380f, 742.75f, 380f, 730f)
                lineTo(380f, 580f)
                close()
                moveTo(580f, 380f)
                lineTo(730f, 380f)
                quadTo(742.75f, 380f, 751.38f, 388.68f)
                quadTo(760f, 397.35f, 760f, 410.18f)
                quadTo(760f, 423f, 751.38f, 431.5f)
                quadTo(742.75f, 440f, 730f, 440f)
                lineTo(550f, 440f)
                quadTo(537.25f, 440f, 528.63f, 431.37f)
                quadTo(520f, 422.75f, 520f, 410f)
                lineTo(520f, 230f)
                quadTo(520f, 217.25f, 528.68f, 208.62f)
                quadTo(537.35f, 200f, 550.18f, 200f)
                quadTo(563f, 200f, 571.5f, 208.62f)
                quadTo(580f, 217.25f, 580f, 230f)
                lineTo(580f, 380f)
                close()
            }
        }.build()
        return _CollapseContent!!
    }

@Suppress("ObjectPropertyName")
private var _CollapseContent: ImageVector? = null
