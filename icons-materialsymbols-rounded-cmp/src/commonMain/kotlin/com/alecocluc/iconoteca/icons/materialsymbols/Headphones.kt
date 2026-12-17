package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Headphones: ImageVector
    get() {
        if (_Headphones != null) {
            return _Headphones!!
        }
        _Headphones = ImageVector.Builder(
            name = "Headphones",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(268f, 840f)
                lineTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 480f)
                quadTo(120f, 405f, 148.5f, 339.5f)
                quadTo(177f, 274f, 225.5f, 225.5f)
                quadTo(274f, 177f, 339.5f, 148.5f)
                quadTo(405f, 120f, 480f, 120f)
                quadTo(555f, 120f, 620.5f, 148.5f)
                quadTo(686f, 177f, 734.5f, 225.5f)
                quadTo(783f, 274f, 811.5f, 339.5f)
                quadTo(840f, 405f, 840f, 480f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(692f, 840f)
                quadTo(667.25f, 840f, 649.63f, 822.37f)
                quadTo(632f, 804.75f, 632f, 780f)
                lineTo(632f, 604f)
                quadTo(632f, 579.25f, 649.63f, 561.62f)
                quadTo(667.25f, 544f, 692f, 544f)
                lineTo(780f, 544f)
                lineTo(780f, 480f)
                quadTo(780f, 354.64f, 692.5f, 267.32f)
                quadTo(605f, 180f, 480f, 180f)
                quadTo(355f, 180f, 267.5f, 267.32f)
                quadTo(180f, 354.64f, 180f, 480f)
                lineTo(180f, 544f)
                lineTo(268f, 544f)
                quadTo(292.75f, 544f, 310.38f, 561.62f)
                quadTo(328f, 579.25f, 328f, 604f)
                lineTo(328f, 780f)
                quadTo(328f, 804.75f, 310.38f, 822.37f)
                quadTo(292.75f, 840f, 268f, 840f)
                close()
                moveTo(268f, 604f)
                lineTo(180f, 604f)
                lineTo(180f, 780f)
                lineTo(268f, 780f)
                lineTo(268f, 604f)
                close()
                moveTo(692f, 604f)
                lineTo(692f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 604f)
                lineTo(692f, 604f)
                close()
                moveTo(268f, 604f)
                lineTo(180f, 604f)
                lineTo(268f, 604f)
                close()
                moveTo(692f, 604f)
                lineTo(780f, 604f)
                lineTo(692f, 604f)
                close()
            }
        }.build()
        return _Headphones!!
    }

@Suppress("ObjectPropertyName")
private var _Headphones: ImageVector? = null
