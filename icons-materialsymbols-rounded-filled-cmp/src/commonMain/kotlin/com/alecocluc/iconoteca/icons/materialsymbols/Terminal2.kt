package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Terminal2: ImageVector
    get() {
        if (_Terminal2 != null) {
            return _Terminal2!!
        }
        _Terminal2 = ImageVector.Builder(
            name = "Terminal2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(530f, 800f)
                quadTo(517.25f, 800f, 508.63f, 791.32f)
                quadTo(500f, 782.65f, 500f, 769.82f)
                quadTo(500f, 757f, 508.63f, 748.5f)
                quadTo(517.25f, 740f, 530f, 740f)
                lineTo(770f, 740f)
                quadTo(782.75f, 740f, 791.38f, 748.68f)
                quadTo(800f, 757.35f, 800f, 770.18f)
                quadTo(800f, 783f, 791.38f, 791.5f)
                quadTo(782.75f, 800f, 770f, 800f)
                lineTo(530f, 800f)
                close()
                moveTo(344f, 386f)
                lineTo(182f, 223f)
                quadTo(173f, 214.2f, 173f, 202.1f)
                quadTo(173f, 190f, 182f, 181f)
                quadTo(191f, 172f, 203f, 172f)
                quadTo(215f, 172f, 224f, 181f)
                lineTo(408f, 365f)
                quadTo(417f, 374f, 417f, 386f)
                quadTo(417f, 398f, 408f, 407f)
                lineTo(224f, 591f)
                quadTo(215f, 600f, 203f, 600f)
                quadTo(191f, 600f, 182f, 590.95f)
                quadTo(173f, 581.89f, 173f, 569.45f)
                quadTo(173f, 557f, 182f, 548f)
                lineTo(344f, 386f)
                close()
            }
        }.build()
        return _Terminal2!!
    }

@Suppress("ObjectPropertyName")
private var _Terminal2: ImageVector? = null
