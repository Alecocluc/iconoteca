package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NoFood: ImageVector
    get() {
        if (_NoFood != null) {
            return _NoFood!!
        }
        _NoFood = ImageVector.Builder(
            name = "NoFood",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(862f, 776f)
                lineTo(808f, 722f)
                lineTo(851f, 280f)
                lineTo(453f, 280f)
                lineTo(446f, 220f)
                lineTo(651f, 220f)
                lineTo(651f, 40f)
                lineTo(711f, 40f)
                lineTo(711f, 220f)
                lineTo(920f, 220f)
                lineTo(862f, 776f)
                close()
                moveTo(636f, 551f)
                close()
                moveTo(833f, 919f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(40f, 784f)
                lineTo(40f, 724f)
                lineTo(648f, 724f)
                lineTo(648f, 784f)
                lineTo(40f, 784f)
                close()
                moveTo(70f, 920f)
                quadTo(58f, 920f, 49f, 911f)
                quadTo(40f, 902f, 40f, 890f)
                lineTo(40f, 860f)
                lineTo(648f, 860f)
                lineTo(648f, 890f)
                quadTo(648f, 902f, 639f, 911f)
                quadTo(630f, 920f, 618f, 920f)
                lineTo(70f, 920f)
                close()
                moveTo(430f, 430f)
                lineTo(430f, 490f)
                quadTo(410f, 486f, 388.5f, 484.5f)
                quadTo(367f, 483f, 344f, 483f)
                quadTo(243f, 483f, 187f, 514f)
                quadTo(131f, 545f, 112f, 596f)
                lineTo(596f, 596f)
                lineTo(656f, 656f)
                lineTo(41f, 656f)
                quadTo(41f, 559f, 112.5f, 491f)
                quadTo(184f, 423f, 344f, 423f)
                quadTo(367f, 423f, 388.5f, 425f)
                quadTo(410f, 427f, 430f, 430f)
                close()
                moveTo(344f, 596f)
                close()
            }
        }.build()
        return _NoFood!!
    }

@Suppress("ObjectPropertyName")
private var _NoFood: ImageVector? = null
