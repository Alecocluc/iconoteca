package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BottomPanelClose: ImageVector
    get() {
        if (_BottomPanelClose != null) {
            return _BottomPanelClose!!
        }
        _BottomPanelClose = ImageVector.Builder(
            name = "BottomPanelClose",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 433f)
                lineTo(616f, 297f)
                lineTo(344f, 297f)
                lineTo(480f, 433f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 633f)
                lineTo(180f, 633f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 573f)
                lineTo(780f, 573f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 573f)
                close()
                moveTo(180f, 633f)
                lineTo(180f, 780f)
                lineTo(180f, 633f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _BottomPanelClose!!
    }

@Suppress("ObjectPropertyName")
private var _BottomPanelClose: ImageVector? = null
