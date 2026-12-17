package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Scale: ImageVector
    get() {
        if (_Scale != null) {
            return _Scale!!
        }
        _Scale = ImageVector.Builder(
            name = "Scale",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                quadTo(80f, 773f, 111f, 695f)
                quadTo(142f, 617f, 190f, 565.5f)
                quadTo(238f, 514f, 296.5f, 485.5f)
                quadTo(355f, 457f, 410f, 449f)
                lineTo(410f, 310f)
                quadTo(273f, 293f, 176.5f, 230.5f)
                quadTo(80f, 168f, 80f, 80f)
                lineTo(880f, 80f)
                quadTo(880f, 168f, 783.5f, 230.5f)
                quadTo(687f, 293f, 550f, 310f)
                lineTo(550f, 449f)
                quadTo(605f, 457f, 663.5f, 485.5f)
                quadTo(722f, 514f, 770f, 565.5f)
                quadTo(818f, 617f, 849f, 695f)
                quadTo(880f, 773f, 880f, 880f)
                lineTo(640f, 880f)
                lineTo(640f, 820f)
                lineTo(817f, 820f)
                quadTo(799f, 668f, 706f, 585.5f)
                quadTo(613f, 503f, 480f, 503f)
                quadTo(347f, 503f, 254f, 585.5f)
                quadTo(161f, 668f, 143f, 820f)
                lineTo(320f, 820f)
                lineTo(320f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(676f, 218.5f)
                quadTo(766f, 182f, 795f, 140f)
                lineTo(165f, 140f)
                quadTo(194f, 182f, 284f, 218.5f)
                quadTo(374f, 255f, 480f, 255f)
                quadTo(586f, 255f, 676f, 218.5f)
                close()
                moveTo(480f, 880f)
                quadTo(447f, 880f, 423.5f, 856.5f)
                quadTo(400f, 833f, 400f, 800f)
                quadTo(400f, 783f, 406.5f, 769f)
                quadTo(413f, 755f, 424f, 744f)
                quadTo(448f, 720f, 506.5f, 694f)
                quadTo(565f, 668f, 640f, 640f)
                quadTo(611f, 715f, 585.5f, 773.5f)
                quadTo(560f, 832f, 536f, 856f)
                quadTo(525f, 867f, 511f, 873.5f)
                quadTo(497f, 880f, 480f, 880f)
                close()
                moveTo(480f, 255f)
                close()
            }
        }.build()
        return _Scale!!
    }

@Suppress("ObjectPropertyName")
private var _Scale: ImageVector? = null
