package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TopPanelOpen: ImageVector
    get() {
        if (_TopPanelOpen != null) {
            return _TopPanelOpen!!
        }
        _TopPanelOpen = ImageVector.Builder(
            name = "TopPanelOpen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(501f, 642f)
                lineTo(590f, 553f)
                quadTo(597f, 546f, 593.46f, 536.5f)
                quadTo(589.92f, 527f, 580f, 527f)
                lineTo(380f, 527f)
                quadTo(370.08f, 527f, 366.54f, 536.5f)
                quadTo(363f, 546f, 370f, 553f)
                lineTo(459f, 642f)
                quadTo(468f, 651f, 480f, 651f)
                quadTo(492f, 651f, 501f, 642f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(780f, 327f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 327f)
                lineTo(780f, 327f)
                close()
                moveTo(180f, 387f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 387f)
                lineTo(180f, 387f)
                close()
                moveTo(180f, 327f)
                lineTo(180f, 180f)
                lineTo(180f, 327f)
                close()
            }
        }.build()
        return _TopPanelOpen!!
    }

@Suppress("ObjectPropertyName")
private var _TopPanelOpen: ImageVector? = null
