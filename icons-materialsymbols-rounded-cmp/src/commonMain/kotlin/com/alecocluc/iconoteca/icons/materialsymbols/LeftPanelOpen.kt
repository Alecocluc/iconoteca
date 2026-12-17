package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LeftPanelOpen: ImageVector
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
                moveTo(527f, 380f)
                lineTo(527f, 580f)
                quadTo(527f, 589.92f, 536.5f, 593.46f)
                quadTo(546f, 597f, 553f, 590f)
                lineTo(642f, 501f)
                quadTo(651f, 492f, 651f, 480f)
                quadTo(651f, 468f, 642f, 459f)
                lineTo(553f, 370f)
                quadTo(546f, 363f, 536.5f, 366.54f)
                quadTo(527f, 370.08f, 527f, 380f)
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
                moveTo(327f, 780f)
                lineTo(327f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(327f, 780f)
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
            }
        }.build()
        return _LeftPanelOpen!!
    }

@Suppress("ObjectPropertyName")
private var _LeftPanelOpen: ImageVector? = null
