package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PlayLesson: ImageVector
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
                moveTo(366f, 359f)
                lineTo(439f, 404f)
                quadTo(447f, 409f, 454.5f, 404.5f)
                quadTo(462f, 400f, 462f, 391f)
                lineTo(462f, 170f)
                quadTo(462f, 157f, 453.5f, 148.5f)
                quadTo(445f, 140f, 432f, 140f)
                lineTo(300f, 140f)
                quadTo(287f, 140f, 278.5f, 148.5f)
                quadTo(270f, 157f, 270f, 170f)
                lineTo(270f, 391f)
                quadTo(270f, 400f, 277.5f, 404.5f)
                quadTo(285f, 409f, 293f, 404f)
                lineTo(366f, 359f)
                close()
                moveTo(592f, 864f)
                quadTo(536f, 808f, 536f, 728f)
                quadTo(536f, 648f, 592f, 592f)
                quadTo(648f, 536f, 729f, 536f)
                quadTo(808f, 536f, 864f, 592f)
                quadTo(920f, 648f, 920f, 728f)
                quadTo(920f, 808f, 864f, 864f)
                quadTo(808f, 920f, 728f, 920f)
                quadTo(648f, 920f, 592f, 864f)
                close()
                moveTo(702f, 805f)
                lineTo(802f, 741f)
                quadTo(809f, 736f, 809f, 728f)
                quadTo(809f, 720f, 802f, 715f)
                lineTo(702f, 651f)
                quadTo(694f, 646f, 686.5f, 650f)
                quadTo(679f, 654f, 679f, 663f)
                lineTo(679f, 793f)
                quadTo(679f, 802f, 686.5f, 806f)
                quadTo(694f, 810f, 702f, 805f)
                close()
                moveTo(180f, 881f)
                quadTo(155f, 881f, 137.5f, 863.5f)
                quadTo(120f, 846f, 120f, 821f)
                lineTo(120f, 140f)
                quadTo(120f, 115f, 137.5f, 97.5f)
                quadTo(155f, 80f, 180f, 80f)
                lineTo(700f, 80f)
                quadTo(725f, 80f, 742.5f, 97.5f)
                quadTo(760f, 115f, 760f, 140.21f)
                lineTo(760f, 457.92f)
                quadTo(760f, 466.9f, 753.5f, 472.54f)
                quadTo(747f, 478.17f, 738f, 478.17f)
                quadTo(685f, 476.16f, 637f, 493.84f)
                quadTo(589f, 511.53f, 550f, 549.87f)
                quadTo(515f, 583.88f, 495.5f, 629.89f)
                quadTo(476f, 675.91f, 476f, 727.92f)
                quadTo(476f, 758.93f, 482f, 788.93f)
                quadTo(488f, 818.94f, 501f, 845.95f)
                quadTo(507f, 858f, 501f, 869.5f)
                quadTo(495f, 881f, 482f, 881f)
                lineTo(180f, 881f)
                close()
            }
        }.build()
        return _PlayLesson!!
    }

@Suppress("ObjectPropertyName")
private var _PlayLesson: ImageVector? = null
