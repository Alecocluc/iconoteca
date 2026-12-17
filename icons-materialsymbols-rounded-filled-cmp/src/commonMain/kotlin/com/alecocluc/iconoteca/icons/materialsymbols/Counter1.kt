package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Counter1: ImageVector
    get() {
        if (_Counter1 != null) {
            return _Counter1!!
        }
        _Counter1 = ImageVector.Builder(
            name = "Counter1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480.27f, 880f)
                quadTo(397.53f, 880f, 324.77f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635.16f)
                quadTo(80f, 562.32f, 80f, 479.5f)
                quadTo(80f, 396.68f, 111.5f, 323.84f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 324.84f, 111.5f)
                quadTo(397.68f, 80f, 480.5f, 80f)
                quadTo(563.32f, 80f, 636.16f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 479.73f)
                quadTo(880f, 562.47f, 848.5f, 635.23f)
                quadTo(817f, 708f, 763f, 762.32f)
                quadTo(709f, 816.63f, 636f, 848.32f)
                quadTo(563f, 880f, 480.27f, 880f)
                close()
                moveTo(472f, 337f)
                lineTo(472f, 653f)
                quadTo(472f, 665.75f, 480.68f, 674.37f)
                quadTo(489.35f, 683f, 502.18f, 683f)
                quadTo(515f, 683f, 523.5f, 674.37f)
                quadTo(532f, 665.75f, 532f, 653f)
                lineTo(532f, 307f)
                quadTo(532f, 294.25f, 523.38f, 285.62f)
                quadTo(514.75f, 277f, 502f, 277f)
                lineTo(419f, 277f)
                quadTo(406.25f, 277f, 397.63f, 285.68f)
                quadTo(389f, 294.35f, 389f, 307.18f)
                quadTo(389f, 320f, 397.63f, 328.5f)
                quadTo(406.25f, 337f, 419f, 337f)
                lineTo(472f, 337f)
                close()
            }
        }.build()
        return _Counter1!!
    }

@Suppress("ObjectPropertyName")
private var _Counter1: ImageVector? = null
