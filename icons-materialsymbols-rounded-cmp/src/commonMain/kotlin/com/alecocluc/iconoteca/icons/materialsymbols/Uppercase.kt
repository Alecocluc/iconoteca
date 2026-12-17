package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Uppercase: ImageVector
    get() {
        if (_Uppercase != null) {
            return _Uppercase!!
        }
        _Uppercase = ImageVector.Builder(
            name = "Uppercase",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(682.5f, 711.5f)
                quadTo(674f, 703f, 674f, 690f)
                lineTo(674f, 434f)
                lineTo(621f, 487f)
                quadTo(612f, 496f, 600f, 496f)
                quadTo(588f, 496f, 579f, 487f)
                quadTo(570f, 478f, 570f, 466f)
                quadTo(570f, 454f, 579f, 445f)
                lineTo(683f, 341f)
                quadTo(692f, 332f, 704f, 332f)
                quadTo(716f, 332f, 725f, 341f)
                lineTo(829f, 445f)
                quadTo(838f, 454f, 838f, 466f)
                quadTo(838f, 478f, 829f, 487f)
                quadTo(820f, 496f, 808f, 496f)
                quadTo(796f, 496f, 787f, 487f)
                lineTo(734f, 434f)
                lineTo(734f, 690f)
                quadTo(734f, 703f, 725.5f, 711.5f)
                quadTo(717f, 720f, 704f, 720f)
                quadTo(691f, 720f, 682.5f, 711.5f)
                close()
                moveTo(254f, 599f)
                lineTo(217f, 704f)
                quadTo(215f, 711f, 208.5f, 715.5f)
                quadTo(202f, 720f, 194f, 720f)
                quadTo(181f, 720f, 174f, 710f)
                quadTo(167f, 700f, 172f, 688f)
                lineTo(315f, 296f)
                quadTo(318f, 288f, 324f, 284f)
                quadTo(330f, 280f, 338f, 280f)
                lineTo(357f, 280f)
                quadTo(365f, 280f, 371f, 284f)
                quadTo(377f, 288f, 380f, 296f)
                lineTo(524f, 688f)
                quadTo(529f, 700f, 521.5f, 710f)
                quadTo(514f, 720f, 501f, 720f)
                quadTo(493f, 720f, 486.5f, 716f)
                quadTo(480f, 712f, 478f, 704f)
                lineTo(441f, 599f)
                lineTo(254f, 599f)
                close()
                moveTo(270f, 555f)
                lineTo(425f, 555f)
                lineTo(348f, 338f)
                lineTo(346f, 338f)
                lineTo(270f, 555f)
                close()
            }
        }.build()
        return _Uppercase!!
    }

@Suppress("ObjectPropertyName")
private var _Uppercase: ImageVector? = null
