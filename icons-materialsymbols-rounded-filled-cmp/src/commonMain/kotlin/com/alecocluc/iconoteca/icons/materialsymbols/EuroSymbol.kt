package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.EuroSymbol: ImageVector
    get() {
        if (_EuroSymbol != null) {
            return _EuroSymbol!!
        }
        _EuroSymbol = ImageVector.Builder(
            name = "EuroSymbol",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(602f, 840f)
                quadTo(480f, 840f, 389f, 772f)
                quadTo(298f, 704f, 269f, 593f)
                lineTo(150f, 593f)
                quadTo(137f, 593f, 128.5f, 584.5f)
                quadTo(120f, 576f, 120f, 563f)
                quadTo(120f, 550f, 128.5f, 541.5f)
                quadTo(137f, 533f, 150f, 533f)
                lineTo(255f, 533f)
                quadTo(253f, 521f, 252f, 506.5f)
                quadTo(251f, 492f, 251f, 480f)
                quadTo(251f, 468f, 252f, 453.5f)
                quadTo(253f, 439f, 255f, 427f)
                lineTo(150f, 427f)
                quadTo(137f, 427f, 128.5f, 418.5f)
                quadTo(120f, 410f, 120f, 397f)
                quadTo(120f, 384f, 128.5f, 375.5f)
                quadTo(137f, 367f, 150f, 367f)
                lineTo(269f, 367f)
                quadTo(301f, 252f, 390.5f, 186f)
                quadTo(480f, 120f, 602f, 120f)
                quadTo(662f, 120f, 715f, 136.5f)
                quadTo(768f, 153f, 813f, 187f)
                quadTo(825f, 196f, 825.5f, 210.5f)
                quadTo(826f, 225f, 815f, 236f)
                quadTo(804f, 247f, 790f, 247.5f)
                quadTo(776f, 248f, 763f, 240f)
                quadTo(728f, 216f, 686.5f, 203.5f)
                quadTo(645f, 191f, 602f, 191f)
                quadTo(506f, 191f, 438.5f, 237.5f)
                quadTo(371f, 284f, 345f, 367f)
                lineTo(573f, 367f)
                quadTo(586f, 367f, 594.5f, 375.5f)
                quadTo(603f, 384f, 603f, 397f)
                quadTo(603f, 410f, 594.5f, 418.5f)
                quadTo(586f, 427f, 573f, 427f)
                lineTo(327f, 427f)
                quadTo(324f, 439f, 323f, 453.5f)
                quadTo(322f, 468f, 322f, 480f)
                quadTo(322f, 492f, 323f, 506.5f)
                quadTo(324f, 521f, 327f, 533f)
                lineTo(573f, 533f)
                quadTo(586f, 533f, 594.5f, 541.5f)
                quadTo(603f, 550f, 603f, 563f)
                quadTo(603f, 576f, 594.5f, 584.5f)
                quadTo(586f, 593f, 573f, 593f)
                lineTo(345f, 593f)
                quadTo(370f, 678f, 441f, 723.5f)
                quadTo(512f, 769f, 602f, 769f)
                quadTo(645f, 769f, 686.5f, 756.5f)
                quadTo(728f, 744f, 763f, 720f)
                quadTo(775f, 712f, 790f, 712f)
                quadTo(805f, 712f, 816f, 723f)
                quadTo(827f, 734f, 825.5f, 748.5f)
                quadTo(824f, 763f, 813f, 771f)
                quadTo(765f, 806f, 712.5f, 823f)
                quadTo(660f, 840f, 602f, 840f)
                close()
            }
        }.build()
        return _EuroSymbol!!
    }

@Suppress("ObjectPropertyName")
private var _EuroSymbol: ImageVector? = null
