package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LeftPanelClose: ImageVector
    get() {
        if (_LeftPanelClose != null) {
            return _LeftPanelClose!!
        }
        _LeftPanelClose = ImageVector.Builder(
            name = "LeftPanelClose",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(663f, 616f)
                lineTo(663f, 344f)
                lineTo(527f, 480f)
                lineTo(663f, 616f)
                close()
                moveTo(180f, 780f)
                lineTo(327f, 780f)
                lineTo(327f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(387f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(387f, 180f)
                lineTo(387f, 780f)
                close()
                moveTo(327f, 780f)
                lineTo(180f, 780f)
                lineTo(327f, 780f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _LeftPanelClose!!
    }

@Suppress("ObjectPropertyName")
private var _LeftPanelClose: ImageVector? = null
