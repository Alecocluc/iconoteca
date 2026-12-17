package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ResetFocus: ImageVector
    get() {
        if (_ResetFocus != null) {
            return _ResetFocus!!
        }
        _ResetFocus = ImageVector.Builder(
            name = "ResetFocus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 640f)
                lineTo(480f, 525f)
                quadTo(480f, 506f, 493f, 493f)
                quadTo(506f, 480f, 525f, 480f)
                lineTo(640f, 480f)
                lineTo(640f, 540f)
                lineTo(540f, 540f)
                lineTo(540f, 640f)
                lineTo(480f, 640f)
                close()
                moveTo(525f, 880f)
                quadTo(506f, 880f, 493f, 867f)
                quadTo(480f, 854f, 480f, 835f)
                lineTo(480f, 720f)
                lineTo(540f, 720f)
                lineTo(540f, 820f)
                lineTo(640f, 820f)
                lineTo(640f, 880f)
                lineTo(525f, 880f)
                close()
                moveTo(820f, 640f)
                lineTo(820f, 540f)
                lineTo(720f, 540f)
                lineTo(720f, 480f)
                lineTo(835f, 480f)
                quadTo(854f, 480f, 867f, 493f)
                quadTo(880f, 506f, 880f, 525f)
                lineTo(880f, 640f)
                lineTo(820f, 640f)
                close()
                moveTo(720f, 880f)
                lineTo(720f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 720f)
                lineTo(880f, 720f)
                lineTo(880f, 835f)
                quadTo(880f, 854f, 867f, 867f)
                quadTo(854f, 880f, 835f, 880f)
                lineTo(720f, 880f)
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
        return _ResetFocus!!
    }

@Suppress("ObjectPropertyName")
private var _ResetFocus: ImageVector? = null
