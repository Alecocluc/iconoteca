package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BottomDrawer: ImageVector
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
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 550f)
                lineTo(239f, 491f)
                lineTo(721f, 491f)
                lineTo(780f, 550f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 635f)
                lineTo(696f, 551f)
                lineTo(264f, 551f)
                lineTo(180f, 635f)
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
