package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.RightPanelClose: ImageVector
    get() {
        if (_RightPanelClose != null) {
            return _RightPanelClose!!
        }
        _RightPanelClose = ImageVector.Builder(
            name = "RightPanelClose",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(297f, 580f)
                quadTo(297f, 589.92f, 306.5f, 593.46f)
                quadTo(316f, 597f, 323f, 590f)
                lineTo(412f, 501f)
                quadTo(421f, 492f, 421f, 480f)
                quadTo(421f, 468f, 412f, 459f)
                lineTo(323f, 370f)
                quadTo(316f, 363f, 306.5f, 366.54f)
                quadTo(297f, 370.08f, 297f, 380f)
                lineTo(297f, 580f)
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
                moveTo(633f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(633f, 180f)
                lineTo(633f, 780f)
                close()
                moveTo(573f, 780f)
                lineTo(573f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(573f, 780f)
                close()
                moveTo(633f, 780f)
                lineTo(780f, 780f)
                lineTo(633f, 780f)
                close()
            }
        }.build()
        return _RightPanelClose!!
    }

@Suppress("ObjectPropertyName")
private var _RightPanelClose: ImageVector? = null
