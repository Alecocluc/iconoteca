package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ResetShadow: ImageVector
    get() {
        if (_ResetShadow != null) {
            return _ResetShadow!!
        }
        _ResetShadow = ImageVector.Builder(
            name = "ResetShadow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(538.5f, 821.5f)
                quadTo(480f, 763f, 480f, 680f)
                quadTo(480f, 597f, 538.5f, 538.5f)
                quadTo(597f, 480f, 680f, 480f)
                quadTo(763f, 480f, 821.5f, 538.5f)
                quadTo(880f, 597f, 880f, 680f)
                quadTo(880f, 763f, 821.5f, 821.5f)
                quadTo(763f, 880f, 680f, 880f)
                quadTo(597f, 880f, 538.5f, 821.5f)
                close()
                moveTo(680f, 820f)
                quadTo(657f, 791f, 644.5f, 755.5f)
                quadTo(632f, 720f, 632f, 680f)
                quadTo(632f, 640f, 644.5f, 604.5f)
                quadTo(657f, 569f, 679f, 540f)
                quadTo(622f, 540f, 581f, 581f)
                quadTo(540f, 622f, 540f, 680f)
                quadTo(540f, 738f, 581f, 779f)
                quadTo(622f, 820f, 680f, 820f)
                close()
                moveTo(480f, 180f)
                quadTo(355f, 180f, 267.5f, 267.5f)
                quadTo(180f, 355f, 180f, 480f)
                quadTo(180f, 561f, 218.5f, 627.5f)
                quadTo(257f, 694f, 320f, 734f)
                lineTo(320f, 650f)
                quadTo(320f, 637f, 328.5f, 628.5f)
                quadTo(337f, 620f, 350f, 620f)
                quadTo(363f, 620f, 371.5f, 628.5f)
                quadTo(380f, 637f, 380f, 650f)
                lineTo(380f, 810f)
                quadTo(380f, 823f, 371.5f, 831.5f)
                quadTo(363f, 840f, 350f, 840f)
                lineTo(190f, 840f)
                quadTo(177f, 840f, 168.5f, 831.5f)
                quadTo(160f, 823f, 160f, 810f)
                quadTo(160f, 797f, 168.5f, 788.5f)
                quadTo(177f, 780f, 190f, 780f)
                lineTo(281f, 780f)
                quadTo(208f, 732f, 164f, 653f)
                quadTo(120f, 574f, 120f, 480f)
                quadTo(120f, 405f, 148.5f, 339.5f)
                quadTo(177f, 274f, 225.5f, 225.5f)
                quadTo(274f, 177f, 339.5f, 148.5f)
                quadTo(405f, 120f, 480f, 120f)
                quadTo(603f, 120f, 696.5f, 192.5f)
                quadTo(790f, 265f, 824f, 377f)
                quadTo(828f, 389f, 822f, 399.5f)
                quadTo(816f, 410f, 804f, 414f)
                quadTo(792f, 418f, 781f, 412f)
                quadTo(770f, 406f, 766f, 394f)
                quadTo(737f, 302f, 659f, 241f)
                quadTo(581f, 180f, 480f, 180f)
                close()
            }
        }.build()
        return _ResetShadow!!
    }

@Suppress("ObjectPropertyName")
private var _ResetShadow: ImageVector? = null
