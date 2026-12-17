package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.InkHighlighterMove: ImageVector
    get() {
        if (_InkHighlighterMove != null) {
            return _InkHighlighterMove!!
        }
        _InkHighlighterMove = ImageVector.Builder(
            name = "InkHighlighterMove",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(617f, 140f)
                lineTo(280f, 140f)
                lineTo(280f, 80f)
                lineTo(677f, 80f)
                lineTo(617f, 140f)
                close()
                moveTo(457f, 300f)
                lineTo(160f, 300f)
                lineTo(160f, 240f)
                lineTo(517f, 240f)
                lineTo(457f, 300f)
                close()
                moveTo(297f, 460f)
                lineTo(40f, 460f)
                lineTo(40f, 400f)
                lineTo(357f, 400f)
                lineTo(297f, 460f)
                close()
                moveTo(604f, 553f)
                lineTo(489f, 438f)
                lineTo(267f, 660f)
                lineTo(382f, 775f)
                lineTo(604f, 553f)
                close()
                moveTo(532f, 395f)
                lineTo(647f, 510f)
                lineTo(860f, 297f)
                lineTo(745f, 182f)
                lineTo(532f, 395f)
                close()
                moveTo(468f, 374f)
                lineTo(668f, 574f)
                lineTo(434f, 808f)
                quadTo(415f, 827f, 381.5f, 827f)
                quadTo(348f, 827f, 329f, 808f)
                lineTo(318f, 797f)
                lineTo(275f, 840f)
                lineTo(120f, 840f)
                lineTo(240f, 720f)
                lineTo(236f, 716f)
                quadTo(214f, 694f, 214.5f, 660.5f)
                quadTo(215f, 627f, 237f, 605f)
                lineTo(468f, 374f)
                close()
                moveTo(468f, 374f)
                lineTo(705f, 137f)
                quadTo(722f, 120f, 748f, 120f)
                quadTo(774f, 120f, 791f, 137f)
                lineTo(903f, 249f)
                quadTo(920f, 266f, 919.5f, 294.5f)
                quadTo(919f, 323f, 902f, 340f)
                lineTo(668f, 574f)
                lineTo(468f, 374f)
                close()
            }
        }.build()
        return _InkHighlighterMove!!
    }

@Suppress("ObjectPropertyName")
private var _InkHighlighterMove: ImageVector? = null
