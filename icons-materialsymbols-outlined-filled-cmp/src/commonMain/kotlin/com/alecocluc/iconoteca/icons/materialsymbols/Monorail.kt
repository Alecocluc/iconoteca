package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Monorail: ImageVector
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
                quadTo(729.5f, 80f, 764.75f, 115.25f)
                quadTo(800f, 150.5f, 800f, 200f)
                lineTo(800f, 655f)
                quadTo(800f, 699.25f, 769.25f, 729.62f)
                quadTo(738.5f, 760f, 695f, 760f)
                lineTo(570f, 760f)
                lineTo(570f, 640f)
                lineTo(390f, 640f)
                lineTo(390f, 760f)
                lineTo(265f, 760f)
                quadTo(220.75f, 760f, 190.38f, 729.62f)
                quadTo(160f, 699.25f, 160f, 655f)
                lineTo(160f, 200f)
                quadTo(160f, 150.5f, 194.5f, 115.25f)
                quadTo(229f, 80f, 280f, 80f)
                close()
                moveTo(220f, 260f)
                lineTo(220f, 410f)
                lineTo(740f, 410f)
                lineTo(740f, 260f)
                lineTo(220f, 260f)
                close()
            }
        }.build()
        return _Monorail!!
    }

@Suppress("ObjectPropertyName")
private var _Monorail: ImageVector? = null
