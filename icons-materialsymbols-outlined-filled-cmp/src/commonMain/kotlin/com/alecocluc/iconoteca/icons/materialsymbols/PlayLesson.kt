package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PlayLesson: ImageVector
    get() {
        if (_PlayLesson != null) {
            return _PlayLesson!!
        }
        _PlayLesson = ImageVector.Builder(
            name = "PlayLesson",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 140f)
                lineTo(270f, 418f)
                lineTo(366f, 359f)
                lineTo(462f, 418f)
                lineTo(462f, 140f)
                lineTo(270f, 140f)
                close()
                moveTo(592f, 863.77f)
                quadTo(536f, 807.55f, 536f, 727.77f)
                quadTo(536f, 648f, 592f, 592f)
                quadTo(648f, 536f, 729f, 536f)
                quadTo(808.27f, 536f, 864.13f, 592.23f)
                quadTo(920f, 648.45f, 920f, 728.23f)
                quadTo(920f, 808f, 863.77f, 864f)
                quadTo(807.55f, 920f, 727.77f, 920f)
                quadTo(648f, 920f, 592f, 863.77f)
                close()
                moveTo(679f, 820f)
                lineTo(822f, 728f)
                lineTo(679f, 636f)
                lineTo(679f, 820f)
                close()
                moveTo(476f, 727.73f)
                quadTo(476f, 770f, 486.5f, 809.5f)
                quadTo(497f, 849f, 522f, 881f)
                lineTo(180f, 881f)
                quadTo(155.25f, 881f, 137.63f, 863.37f)
                quadTo(120f, 845.75f, 120f, 821f)
                lineTo(120f, 140f)
                quadTo(120f, 115.25f, 137.63f, 97.62f)
                quadTo(155.25f, 80f, 180f, 80f)
                lineTo(700f, 80f)
                quadTo(724.75f, 80f, 742.38f, 97.62f)
                quadTo(760f, 115.25f, 760f, 140f)
                lineTo(760f, 479f)
                quadTo(752.19f, 478f, 744.37f, 477.5f)
                quadTo(736.56f, 477f, 728.74f, 477f)
                quadTo(624.19f, 477f, 550.09f, 550.14f)
                quadTo(476f, 623.28f, 476f, 727.73f)
                close()
            }
        }.build()
        return _PlayLesson!!
    }

@Suppress("ObjectPropertyName")
private var _PlayLesson: ImageVector? = null
