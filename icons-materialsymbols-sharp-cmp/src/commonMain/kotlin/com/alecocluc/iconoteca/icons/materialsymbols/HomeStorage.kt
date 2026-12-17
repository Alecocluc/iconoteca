package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.HomeStorage: ImageVector
    get() {
        if (_HomeStorage != null) {
            return _HomeStorage!!
        }
        _HomeStorage = ImageVector.Builder(
            name = "HomeStorage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 840f)
                lineTo(120f, 360f)
                lineTo(840f, 360f)
                lineTo(760f, 840f)
                lineTo(200f, 840f)
                close()
                moveTo(250f, 780f)
                lineTo(710f, 780f)
                lineTo(767f, 420f)
                lineTo(193f, 420f)
                lineTo(250f, 780f)
                close()
                moveTo(370f, 580f)
                lineTo(590f, 580f)
                lineTo(590f, 520f)
                lineTo(370f, 520f)
                lineTo(370f, 580f)
                close()
                moveTo(210f, 300f)
                lineTo(210f, 240f)
                lineTo(750f, 240f)
                lineTo(750f, 300f)
                lineTo(210f, 300f)
                close()
                moveTo(290f, 180f)
                lineTo(290f, 120f)
                lineTo(670f, 120f)
                lineTo(670f, 180f)
                lineTo(290f, 180f)
                close()
                moveTo(250f, 780f)
                lineTo(710f, 780f)
                lineTo(250f, 780f)
                close()
            }
        }.build()
        return _HomeStorage!!
    }

@Suppress("ObjectPropertyName")
private var _HomeStorage: ImageVector? = null
