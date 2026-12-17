package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BottomDrawer: ImageVector
    get() {
        if (_BottomDrawer != null) {
            return _BottomDrawer!!
        }
        _BottomDrawer = ImageVector.Builder(
            name = "BottomDrawer",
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
                moveTo(180f, 521f)
                quadTo(197f, 505f, 218f, 498f)
                quadTo(239f, 491f, 264f, 491f)
                lineTo(696f, 491f)
                quadTo(721f, 491f, 742.5f, 498f)
                quadTo(764f, 505f, 780f, 521f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 521f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 635f)
                quadTo(780f, 600.35f, 755.33f, 575.67f)
                quadTo(730.65f, 551f, 696f, 551f)
                lineTo(264f, 551f)
                quadTo(229.35f, 551f, 204.68f, 575.67f)
                quadTo(180f, 600.35f, 180f, 635f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _BottomDrawer!!
    }

@Suppress("ObjectPropertyName")
private var _BottomDrawer: ImageVector? = null
