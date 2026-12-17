package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BottomPanelOpen: ImageVector
    get() {
        if (_BottomPanelOpen != null) {
            return _BottomPanelOpen!!
        }
        _BottomPanelOpen = ImageVector.Builder(
            name = "BottomPanelOpen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 433f)
                lineTo(580f, 433f)
                quadTo(589.92f, 433f, 593.46f, 423.5f)
                quadTo(597f, 414f, 590f, 407f)
                lineTo(501f, 318f)
                quadTo(492f, 309f, 480f, 309f)
                quadTo(468f, 309f, 459f, 318f)
                lineTo(370f, 407f)
                quadTo(363f, 414f, 366.54f, 423.5f)
                quadTo(370.08f, 433f, 380f, 433f)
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
                moveTo(180f, 633f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 633f)
                lineTo(180f, 633f)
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
            }
        }.build()
        return _BottomPanelOpen!!
    }

@Suppress("ObjectPropertyName")
private var _BottomPanelOpen: ImageVector? = null
