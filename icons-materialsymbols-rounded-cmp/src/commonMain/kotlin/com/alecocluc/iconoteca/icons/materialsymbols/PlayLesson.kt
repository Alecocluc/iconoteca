package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PlayLesson: ImageVector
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
                moveTo(180f, 881f)
                quadTo(156f, 881f, 138f, 863f)
                quadTo(120f, 845f, 120f, 821f)
                lineTo(120f, 140f)
                quadTo(120f, 116f, 138f, 98f)
                quadTo(156f, 80f, 180f, 80f)
                lineTo(700f, 80f)
                quadTo(724f, 80f, 742f, 98f)
                quadTo(760f, 116f, 760f, 140f)
                lineTo(760f, 445f)
                quadTo(760f, 457.75f, 751.32f, 466.37f)
                quadTo(742.65f, 475f, 729.82f, 475f)
                quadTo(717f, 475f, 708.5f, 466.37f)
                quadTo(700f, 457.75f, 700f, 445f)
                lineTo(700f, 140f)
                lineTo(462f, 140f)
                lineTo(462f, 391f)
                quadTo(462f, 399.61f, 454.5f, 404.3f)
                quadTo(447f, 409f, 439f, 404f)
                lineTo(366f, 359f)
                lineTo(293f, 404f)
                quadTo(285f, 409f, 277.5f, 404.3f)
                quadTo(270f, 399.61f, 270f, 391f)
                lineTo(270f, 140f)
                lineTo(180f, 140f)
                lineTo(180f, 821f)
                lineTo(447f, 821f)
                quadTo(459.75f, 821f, 468.38f, 829.68f)
                quadTo(477f, 838.35f, 477f, 851.18f)
                quadTo(477f, 864f, 468.38f, 872.5f)
                quadTo(459.75f, 881f, 447f, 881f)
                lineTo(180f, 881f)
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
                moveTo(702f, 805f)
                lineTo(802f, 741f)
                quadTo(809f, 736.5f, 809f, 728.25f)
                quadTo(809f, 720f, 802f, 715f)
                lineTo(702f, 651f)
                quadTo(694f, 646f, 686.5f, 650.07f)
                quadTo(679f, 654.13f, 679f, 663f)
                lineTo(679f, 793f)
                quadTo(679f, 801.87f, 686.5f, 805.93f)
                quadTo(694f, 810f, 702f, 805f)
                close()
                moveTo(270f, 140f)
                lineTo(462f, 140f)
                lineTo(270f, 140f)
                close()
                moveTo(180f, 821f)
                lineTo(180f, 140f)
                lineTo(180f, 404.7f)
                lineTo(180f, 359f)
                lineTo(180f, 404.7f)
                lineTo(180f, 140f)
                lineTo(180f, 821f)
                close()
            }
        }.build()
        return _PlayLesson!!
    }

@Suppress("ObjectPropertyName")
private var _PlayLesson: ImageVector? = null
