package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Monorail: ImageVector
    get() {
        if (_Monorail != null) {
            return _Monorail!!
        }
        _Monorail = ImageVector.Builder(
            name = "Monorail",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 697f)
                lineTo(510f, 697f)
                lineTo(510f, 820f)
                lineTo(717f, 820f)
                lineTo(717f, 880f)
                lineTo(243f, 880f)
                lineTo(243f, 820f)
                lineTo(450f, 820f)
                lineTo(450f, 697f)
                close()
                moveTo(280f, 80f)
                lineTo(680f, 80f)
                quadTo(730f, 80f, 765f, 115f)
                quadTo(800f, 150f, 800f, 200f)
                lineTo(800f, 655f)
                quadTo(800f, 699f, 769f, 729.5f)
                quadTo(738f, 760f, 695f, 760f)
                lineTo(570f, 760f)
                lineTo(570f, 640f)
                lineTo(390f, 640f)
                lineTo(390f, 760f)
                lineTo(265f, 760f)
                quadTo(221f, 760f, 190.5f, 729.5f)
                quadTo(160f, 699f, 160f, 655f)
                lineTo(160f, 200f)
                quadTo(160f, 150f, 194.5f, 115f)
                quadTo(229f, 80f, 280f, 80f)
                close()
                moveTo(220f, 470f)
                lineTo(220f, 655f)
                quadTo(220f, 674f, 233f, 687f)
                quadTo(246f, 700f, 265f, 700f)
                lineTo(330f, 700f)
                lineTo(330f, 580f)
                lineTo(630f, 580f)
                lineTo(630f, 700f)
                lineTo(695f, 700f)
                quadTo(713f, 700f, 726.5f, 687f)
                quadTo(740f, 674f, 740f, 655f)
                lineTo(740f, 470f)
                lineTo(220f, 470f)
                close()
                moveTo(220f, 260f)
                lineTo(220f, 410f)
                lineTo(740f, 410f)
                lineTo(740f, 260f)
                lineTo(220f, 260f)
                close()
                moveTo(280f, 140f)
                quadTo(254f, 140f, 237f, 157.5f)
                quadTo(220f, 175f, 220f, 200f)
                lineTo(740f, 200f)
                quadTo(740f, 175f, 722.5f, 157.5f)
                quadTo(705f, 140f, 680f, 140f)
                lineTo(280f, 140f)
                close()
                moveTo(220f, 470f)
                lineTo(740f, 470f)
                lineTo(220f, 470f)
                close()
                moveTo(280f, 200f)
                lineTo(740f, 200f)
                lineTo(220f, 200f)
                lineTo(280f, 200f)
                close()
            }
        }.build()
        return _Monorail!!
    }

@Suppress("ObjectPropertyName")
private var _Monorail: ImageVector? = null
