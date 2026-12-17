package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.More: ImageVector
    get() {
        if (_More != null) {
            return _More!!
        }
        _More = ImageVector.Builder(
            name = "More",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 800f)
                quadTo(336f, 800f, 323f, 793.5f)
                quadTo(310f, 787f, 302f, 776f)
                lineTo(107f, 516f)
                quadTo(95f, 500f, 95f, 480f)
                quadTo(95f, 460f, 107f, 444f)
                lineTo(301f, 184f)
                quadTo(309f, 173f, 322f, 166.5f)
                quadTo(335f, 160f, 349f, 160f)
                lineTo(821f, 160f)
                quadTo(846f, 160f, 863.5f, 177.5f)
                quadTo(881f, 195f, 881f, 220f)
                lineTo(881f, 740f)
                quadTo(881f, 765f, 863.5f, 782.5f)
                quadTo(846f, 800f, 821f, 800f)
                lineTo(350f, 800f)
                close()
                moveTo(424f, 509f)
                quadTo(436f, 497f, 436f, 480f)
                quadTo(436f, 463f, 424f, 451f)
                quadTo(412f, 439f, 395f, 439f)
                quadTo(378f, 439f, 366f, 451f)
                quadTo(354f, 463f, 354f, 480f)
                quadTo(354f, 497f, 366f, 509f)
                quadTo(378f, 521f, 395f, 521f)
                quadTo(412f, 521f, 424f, 509f)
                close()
                moveTo(576f, 509f)
                quadTo(588f, 497f, 588f, 480f)
                quadTo(588f, 463f, 576f, 451f)
                quadTo(564f, 439f, 547f, 439f)
                quadTo(530f, 439f, 518f, 451f)
                quadTo(506f, 463f, 506f, 480f)
                quadTo(506f, 497f, 518f, 509f)
                quadTo(530f, 521f, 547f, 521f)
                quadTo(564f, 521f, 576f, 509f)
                close()
                moveTo(728f, 509f)
                quadTo(740f, 497f, 740f, 480f)
                quadTo(740f, 463f, 728f, 451f)
                quadTo(716f, 439f, 699f, 439f)
                quadTo(682f, 439f, 670f, 451f)
                quadTo(658f, 463f, 658f, 480f)
                quadTo(658f, 497f, 670f, 509f)
                quadTo(682f, 521f, 699f, 521f)
                quadTo(716f, 521f, 728f, 509f)
                close()
            }
        }.build()
        return _More!!
    }

@Suppress("ObjectPropertyName")
private var _More: ImageVector? = null
