package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NoFood: ImageVector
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
                moveTo(833f, 919f)
                lineTo(570f, 656f)
                lineTo(40f, 656f)
                quadTo(40f, 559f, 112f, 491f)
                quadTo(184f, 423f, 344f, 423f)
                quadTo(367f, 423f, 388.5f, 425f)
                quadTo(410f, 427f, 430f, 430f)
                lineTo(430f, 516f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(40f, 788f)
                lineTo(40f, 720f)
                lineTo(648f, 720f)
                lineTo(648f, 788f)
                lineTo(40f, 788f)
                close()
                moveTo(70f, 920f)
                quadTo(57f, 920f, 48.5f, 911.5f)
                quadTo(40f, 903f, 40f, 890f)
                lineTo(40f, 852f)
                lineTo(648f, 852f)
                lineTo(648f, 890f)
                quadTo(648f, 903f, 639.5f, 911.5f)
                quadTo(631f, 920f, 618f, 920f)
                lineTo(70f, 920f)
                close()
                moveTo(862f, 776f)
                lineTo(464f, 378f)
                lineTo(446f, 220f)
                lineTo(651f, 220f)
                lineTo(651f, 40f)
                lineTo(711f, 40f)
                lineTo(711f, 220f)
                lineTo(920f, 220f)
                lineTo(862f, 776f)
                close()
            }
        }.build()
        return _NoFood!!
    }

@Suppress("ObjectPropertyName")
private var _NoFood: ImageVector? = null
