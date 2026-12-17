package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Uppercase: ImageVector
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
                moveTo(678.5f, 711.5f)
                quadTo(670f, 703f, 670f, 690f)
                lineTo(670f, 434f)
                lineTo(617f, 487f)
                quadTo(608f, 496f, 596f, 496f)
                quadTo(584f, 496f, 575f, 487f)
                quadTo(566f, 478f, 566f, 466f)
                quadTo(566f, 454f, 575f, 445f)
                lineTo(679f, 341f)
                quadTo(688f, 332f, 700f, 332f)
                quadTo(712f, 332f, 721f, 341f)
                lineTo(825f, 445f)
                quadTo(834f, 454f, 834f, 466f)
                quadTo(834f, 478f, 825f, 487f)
                quadTo(816f, 496f, 804f, 496f)
                quadTo(792f, 496f, 783f, 487f)
                lineTo(730f, 434f)
                lineTo(730f, 690f)
                quadTo(730f, 703f, 721.5f, 711.5f)
                quadTo(713f, 720f, 700f, 720f)
                quadTo(687f, 720f, 678.5f, 711.5f)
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
