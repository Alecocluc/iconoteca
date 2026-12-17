package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Speed: ImageVector
    get() {
        if (_Speed != null) {
            return _Speed!!
        }
        _Speed = ImageVector.Builder(
            name = "Speed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(418f, 620f)
                quadTo(443f, 645f, 481f, 643.5f)
                quadTo(519f, 642f, 536f, 616f)
                lineTo(716f, 345f)
                quadTo(723f, 334f, 714.5f, 325.5f)
                quadTo(706f, 317f, 695f, 324f)
                lineTo(424f, 504f)
                quadTo(398f, 522f, 395.5f, 558.5f)
                quadTo(393f, 595f, 418f, 620f)
                close()
                moveTo(192f, 800f)
                quadTo(174f, 800f, 158f, 791.5f)
                quadTo(142f, 783f, 134f, 767f)
                quadTo(108f, 719f, 94f, 667f)
                quadTo(80f, 615f, 80f, 561f)
                quadTo(80f, 478f, 111.5f, 405f)
                quadTo(143f, 332f, 197f, 277.5f)
                quadTo(251f, 223f, 323.5f, 191.5f)
                quadTo(396f, 160f, 478f, 160f)
                quadTo(561f, 160f, 634.5f, 191.5f)
                quadTo(708f, 223f, 762.5f, 277.5f)
                quadTo(817f, 332f, 848.5f, 405f)
                quadTo(880f, 478f, 880f, 561f)
                quadTo(880f, 615f, 867f, 667.5f)
                quadTo(854f, 720f, 827f, 767f)
                quadTo(818f, 783f, 802f, 791.5f)
                quadTo(786f, 800f, 768f, 800f)
                lineTo(192f, 800f)
                close()
            }
        }.build()
        return _Speed!!
    }

@Suppress("ObjectPropertyName")
private var _Speed: ImageVector? = null
