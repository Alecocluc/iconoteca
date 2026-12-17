package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.RightPanelOpen: ImageVector
    get() {
        if (_RightPanelOpen != null) {
            return _RightPanelOpen!!
        }
        _RightPanelOpen = ImageVector.Builder(
            name = "RightPanelOpen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(433f, 616f)
                lineTo(433f, 344f)
                lineTo(297f, 480f)
                lineTo(433f, 616f)
                close()
                moveTo(633f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(633f, 180f)
                lineTo(633f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(573f, 780f)
                lineTo(573f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(633f, 780f)
                lineTo(780f, 780f)
                lineTo(633f, 780f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _RightPanelOpen!!
    }

@Suppress("ObjectPropertyName")
private var _RightPanelOpen: ImageVector? = null
