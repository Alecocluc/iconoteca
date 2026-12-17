package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PlayLesson: ImageVector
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
                moveTo(493f, 821f)
                quadTo(496f, 835f, 504.5f, 852f)
                quadTo(513f, 869f, 522f, 881f)
                lineTo(180f, 881f)
                quadTo(156f, 881f, 138f, 863f)
                quadTo(120f, 845f, 120f, 821f)
                lineTo(120f, 140f)
                quadTo(120f, 116f, 138f, 98f)
                quadTo(156f, 80f, 180f, 80f)
                lineTo(700f, 80f)
                quadTo(724f, 80f, 742f, 98f)
                quadTo(760f, 116f, 760f, 140f)
                lineTo(760f, 479f)
                quadTo(746.5f, 477f, 730f, 477f)
                quadTo(713.5f, 477f, 700f, 479f)
                lineTo(700f, 140f)
                lineTo(462f, 140f)
                lineTo(462f, 418f)
                lineTo(366f, 359f)
                lineTo(270f, 418f)
                lineTo(270f, 140f)
                lineTo(180f, 140f)
                lineTo(180f, 821f)
                lineTo(493f, 821f)
                close()
                moveTo(591.5f, 864.5f)
                quadTo(536f, 809f, 536f, 728f)
                quadTo(536f, 647f, 591.5f, 591.5f)
                quadTo(647f, 536f, 728f, 536f)
                quadTo(809f, 536f, 864.5f, 591.5f)
                quadTo(920f, 647f, 920f, 728f)
                quadTo(920f, 809f, 864.5f, 864.5f)
                quadTo(809f, 920f, 728f, 920f)
                quadTo(647f, 920f, 591.5f, 864.5f)
                close()
                moveTo(679f, 820f)
                lineTo(822f, 728f)
                lineTo(679f, 636f)
                lineTo(679f, 820f)
                close()
                moveTo(270f, 140f)
                lineTo(462f, 140f)
                lineTo(270f, 140f)
                close()
                moveTo(493f, 140f)
                lineTo(180f, 140f)
                lineTo(700f, 140f)
                lineTo(477f, 140f)
                lineTo(493f, 140f)
                close()
            }
        }.build()
        return _PlayLesson!!
    }

@Suppress("ObjectPropertyName")
private var _PlayLesson: ImageVector? = null
