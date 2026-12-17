package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FlexDirection: ImageVector
    get() {
        if (_FlexDirection != null) {
            return _FlexDirection!!
        }
        _FlexDirection = ImageVector.Builder(
            name = "FlexDirection",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 770f)
                lineTo(80f, 550f)
                quadTo(80f, 537f, 88.5f, 528.5f)
                quadTo(97f, 520f, 110f, 520f)
                lineTo(410f, 520f)
                quadTo(423f, 520f, 431.5f, 528.5f)
                quadTo(440f, 537f, 440f, 550f)
                lineTo(440f, 770f)
                quadTo(440f, 783f, 431.5f, 791.5f)
                quadTo(423f, 800f, 410f, 800f)
                lineTo(110f, 800f)
                quadTo(97f, 800f, 88.5f, 791.5f)
                quadTo(80f, 783f, 80f, 770f)
                close()
                moveTo(80f, 410f)
                lineTo(80f, 190f)
                quadTo(80f, 177f, 88.5f, 168.5f)
                quadTo(97f, 160f, 110f, 160f)
                lineTo(410f, 160f)
                quadTo(423f, 160f, 431.5f, 168.5f)
                quadTo(440f, 177f, 440f, 190f)
                lineTo(440f, 410f)
                quadTo(440f, 423f, 431.5f, 431.5f)
                quadTo(423f, 440f, 410f, 440f)
                lineTo(110f, 440f)
                quadTo(97f, 440f, 88.5f, 431.5f)
                quadTo(80f, 423f, 80f, 410f)
                close()
                moveTo(140f, 380f)
                lineTo(380f, 380f)
                lineTo(380f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 380f)
                close()
                moveTo(723f, 786f)
                quadTo(718f, 784f, 713f, 779f)
                lineTo(569f, 635f)
                quadTo(560f, 626f, 560f, 614f)
                quadTo(560f, 602f, 569f, 593f)
                quadTo(578f, 584f, 590f, 584f)
                quadTo(602f, 584f, 611f, 593f)
                lineTo(704f, 685f)
                lineTo(704f, 190f)
                quadTo(704f, 177f, 712.5f, 168.5f)
                quadTo(721f, 160f, 734f, 160f)
                quadTo(747f, 160f, 755.5f, 168.5f)
                quadTo(764f, 177f, 764f, 190f)
                lineTo(764f, 685f)
                lineTo(857f, 593f)
                quadTo(866f, 585f, 878f, 584.5f)
                quadTo(890f, 584f, 899f, 593f)
                quadTo(908f, 602f, 908f, 614f)
                quadTo(908f, 626f, 899f, 635f)
                lineTo(755f, 779f)
                quadTo(750f, 784f, 745f, 786f)
                quadTo(740f, 788f, 734f, 788f)
                quadTo(728f, 788f, 723f, 786f)
                close()
            }
        }.build()
        return _FlexDirection!!
    }

@Suppress("ObjectPropertyName")
private var _FlexDirection: ImageVector? = null
