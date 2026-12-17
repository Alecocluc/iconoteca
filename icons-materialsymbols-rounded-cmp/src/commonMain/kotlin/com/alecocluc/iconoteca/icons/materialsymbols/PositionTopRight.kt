package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PositionTopRight: ImageVector
    get() {
        if (_PositionTopRight != null) {
            return _PositionTopRight!!
        }
        _PositionTopRight = ImageVector.Builder(
            name = "PositionTopRight",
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
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
                moveTo(415f, 377f)
                lineTo(685f, 377f)
                quadTo(703.75f, 377f, 716.88f, 363.82f)
                quadTo(730f, 350.65f, 730f, 331.82f)
                quadTo(730f, 313f, 716.88f, 300f)
                quadTo(703.75f, 287f, 685f, 287f)
                lineTo(415f, 287f)
                quadTo(396.25f, 287f, 383.13f, 300.18f)
                quadTo(370f, 313.35f, 370f, 332.18f)
                quadTo(370f, 351f, 383.13f, 364f)
                quadTo(396.25f, 377f, 415f, 377f)
                close()
            }
        }.build()
        return _PositionTopRight!!
    }

@Suppress("ObjectPropertyName")
private var _PositionTopRight: ImageVector? = null
