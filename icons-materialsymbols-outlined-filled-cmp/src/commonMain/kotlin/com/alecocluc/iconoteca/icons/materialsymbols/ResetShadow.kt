package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ResetShadow: ImageVector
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
                moveTo(835f, 420f)
                lineTo(773f, 420f)
                quadTo(750f, 318f, 669f, 249f)
                quadTo(588f, 180f, 480f, 180f)
                quadTo(355f, 180f, 267.5f, 267.5f)
                quadTo(180f, 355f, 180f, 480f)
                quadTo(180f, 561f, 218.5f, 627.5f)
                quadTo(257f, 694f, 320f, 734f)
                lineTo(320f, 620f)
                lineTo(380f, 620f)
                lineTo(380f, 840f)
                lineTo(160f, 840f)
                lineTo(160f, 780f)
                lineTo(281f, 780f)
                quadTo(208f, 732f, 164f, 653f)
                quadTo(120f, 574f, 120f, 480f)
                quadTo(120f, 405f, 148.5f, 339.5f)
                quadTo(177f, 274f, 225.5f, 225.5f)
                quadTo(274f, 177f, 339.5f, 148.5f)
                quadTo(405f, 120f, 480f, 120f)
                quadTo(614f, 120f, 713.5f, 206f)
                quadTo(813f, 292f, 835f, 420f)
                close()
            }
        }.build()
        return _ResetShadow!!
    }

@Suppress("ObjectPropertyName")
private var _ResetShadow: ImageVector? = null
