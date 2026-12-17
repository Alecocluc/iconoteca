package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TopPanelClose: ImageVector
    get() {
        if (_TopPanelClose != null) {
            return _TopPanelClose!!
        }
        _TopPanelClose = ImageVector.Builder(
            name = "TopPanelClose",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(344f, 663f)
                lineTo(616f, 663f)
                lineTo(480f, 527f)
                lineTo(344f, 663f)
                close()
                moveTo(180f, 327f)
                lineTo(780f, 327f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 327f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 387f)
                lineTo(180f, 387f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 327f)
                lineTo(180f, 180f)
                lineTo(180f, 327f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _TopPanelClose!!
    }

@Suppress("ObjectPropertyName")
private var _TopPanelClose: ImageVector? = null
