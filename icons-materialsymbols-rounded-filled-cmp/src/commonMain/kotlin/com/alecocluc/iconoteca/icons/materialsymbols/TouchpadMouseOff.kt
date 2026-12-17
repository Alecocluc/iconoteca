package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TouchpadMouseOff: ImageVector
    get() {
        if (_TouchpadMouseOff != null) {
            return _TouchpadMouseOff!!
        }
        _TouchpadMouseOff = ImageVector.Builder(
            name = "TouchpadMouseOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(160f, 160f)
                lineTo(411f, 411f)
                quadTo(396f, 440f, 388f, 472.5f)
                quadTo(380f, 505f, 380f, 540f)
                lineTo(380f, 660f)
                quadTo(380f, 688f, 385f, 714f)
                quadTo(390f, 740f, 400f, 765f)
                quadTo(405f, 778f, 398f, 789f)
                quadTo(391f, 800f, 378f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(660f, 260f)
                quadTo(595f, 260f, 539.5f, 287.5f)
                quadTo(484f, 315f, 446f, 360f)
                lineTo(297f, 211f)
                quadTo(283f, 197f, 290.5f, 178.5f)
                quadTo(298f, 160f, 318f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 318f)
                quadTo(880f, 330f, 868f, 335f)
                quadTo(856f, 340f, 847f, 331f)
                quadTo(809f, 297f, 760f, 278.5f)
                quadTo(711f, 260f, 660f, 260f)
                close()
                moveTo(690f, 530f)
                lineTo(690f, 321f)
                quadTo(769f, 333f, 822.5f, 391.5f)
                quadTo(876f, 450f, 880f, 530f)
                lineTo(690f, 530f)
                close()
                moveTo(630f, 321f)
                lineTo(630f, 530f)
                lineTo(616f, 530f)
                lineTo(488f, 402f)
                quadTo(514f, 370f, 550.5f, 349f)
                quadTo(587f, 328f, 630f, 321f)
                close()
                moveTo(853f, 767f)
                lineTo(676f, 590f)
                lineTo(880f, 590f)
                lineTo(880f, 660f)
                quadTo(880f, 689f, 873f, 716f)
                quadTo(866f, 743f, 853f, 767f)
                close()
                moveTo(660f, 880f)
                quadTo(568f, 880f, 504f, 816f)
                quadTo(440f, 752f, 440f, 660f)
                lineTo(440f, 590f)
                lineTo(504f, 590f)
                lineTo(47f, 133f)
                quadTo(38f, 124f, 38f, 111.5f)
                quadTo(38f, 99f, 47f, 90f)
                quadTo(56f, 81f, 68.5f, 81f)
                quadTo(81f, 81f, 90f, 90f)
                lineTo(855f, 855f)
                quadTo(864f, 864f, 864f, 876.5f)
                quadTo(864f, 889f, 855f, 898f)
                quadTo(846f, 907f, 833.5f, 907f)
                quadTo(821f, 907f, 812f, 898f)
                lineTo(767f, 853f)
                quadTo(743f, 866f, 716f, 873f)
                quadTo(689f, 880f, 660f, 880f)
                close()
            }
        }.build()
        return _TouchpadMouseOff!!
    }

@Suppress("ObjectPropertyName")
private var _TouchpadMouseOff: ImageVector? = null
