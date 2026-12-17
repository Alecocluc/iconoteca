package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LeftPanelOpen: ImageVector
    get() {
        if (_LeftPanelOpen != null) {
            return _LeftPanelOpen!!
        }
        _LeftPanelOpen = ImageVector.Builder(
            name = "LeftPanelOpen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(527f, 344f)
                lineTo(527f, 616f)
                lineTo(663f, 480f)
                lineTo(527f, 344f)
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
        return _LeftPanelOpen!!
    }

@Suppress("ObjectPropertyName")
private var _LeftPanelOpen: ImageVector? = null
