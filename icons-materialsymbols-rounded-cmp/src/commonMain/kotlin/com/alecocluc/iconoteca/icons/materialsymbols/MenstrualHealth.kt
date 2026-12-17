package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MenstrualHealth: ImageVector
    get() {
        if (_MenstrualHealth != null) {
            return _MenstrualHealth!!
        }
        _MenstrualHealth = ImageVector.Builder(
            name = "MenstrualHealth",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                lineTo(80f, 160f)
                quadTo(80f, 141f, 96.5f, 133f)
                quadTo(113f, 125f, 128f, 136f)
                lineTo(325f, 283f)
                quadTo(353f, 241f, 385f, 196.5f)
                quadTo(417f, 152f, 454f, 106f)
                quadTo(464f, 94f, 480f, 94f)
                quadTo(496f, 94f, 506f, 106f)
                quadTo(543f, 152f, 575f, 196f)
                quadTo(607f, 240f, 635f, 283f)
                lineTo(832f, 136f)
                quadTo(847f, 125f, 863.5f, 133f)
                quadTo(880f, 141f, 880f, 160f)
                lineTo(880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
                moveTo(200f, 600f)
                quadTo(200f, 544f, 224f, 477.5f)
                quadTo(248f, 411f, 293f, 335f)
                lineTo(140f, 220f)
                lineTo(140f, 480f)
                quadTo(140f, 542f, 160.5f, 596f)
                quadTo(181f, 650f, 217f, 695f)
                quadTo(209f, 672f, 204.5f, 648.5f)
                quadTo(200f, 625f, 200f, 600f)
                close()
                moveTo(635.5f, 755.5f)
                quadTo(700f, 691f, 700f, 600f)
                quadTo(700f, 509f, 640f, 398.5f)
                quadTo(580f, 288f, 480f, 169f)
                quadTo(380f, 290f, 320f, 399.5f)
                quadTo(260f, 509f, 260f, 600f)
                quadTo(260f, 691f, 324.5f, 755.5f)
                quadTo(389f, 820f, 480f, 820f)
                quadTo(571f, 820f, 635.5f, 755.5f)
                close()
                moveTo(760f, 600f)
                quadTo(760f, 625f, 755.5f, 648.5f)
                quadTo(751f, 672f, 743f, 695f)
                quadTo(779f, 650f, 799.5f, 596f)
                quadTo(820f, 542f, 820f, 480f)
                lineTo(820f, 220f)
                lineTo(667f, 335f)
                quadTo(712f, 411f, 736f, 478f)
                quadTo(760f, 545f, 760f, 600f)
                close()
            }
        }.build()
        return _MenstrualHealth!!
    }

@Suppress("ObjectPropertyName")
private var _MenstrualHealth: ImageVector? = null
