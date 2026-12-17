package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Score: ImageVector
    get() {
        if (_Score != null) {
            return _Score!!
        }
        _Score = ImageVector.Builder(
            name = "Score",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(353f, 517f)
                lineTo(520f, 684f)
                lineTo(780f, 424f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 690f)
                lineTo(353f, 517f)
                close()
                moveTo(486f, 474f)
                lineTo(486f, 234f)
                lineTo(536f, 234f)
                lineTo(536f, 474f)
                lineTo(486f, 474f)
                close()
                moveTo(590f, 474f)
                lineTo(536f, 354f)
                lineTo(590f, 234f)
                lineTo(649f, 234f)
                lineTo(596f, 347f)
                lineTo(649f, 474f)
                lineTo(590f, 474f)
                close()
                moveTo(273f, 474f)
                lineTo(273f, 325f)
                lineTo(376f, 325f)
                lineTo(376f, 284f)
                lineTo(273f, 284f)
                lineTo(273f, 234f)
                lineTo(426f, 234f)
                lineTo(426f, 375f)
                lineTo(323f, 375f)
                lineTo(323f, 424f)
                lineTo(426f, 424f)
                lineTo(426f, 474f)
                lineTo(273f, 474f)
                close()
                moveTo(353f, 602f)
                lineTo(175f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 509f)
                lineTo(520f, 769f)
                lineTo(353f, 602f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Score!!
    }

@Suppress("ObjectPropertyName")
private var _Score: ImageVector? = null
