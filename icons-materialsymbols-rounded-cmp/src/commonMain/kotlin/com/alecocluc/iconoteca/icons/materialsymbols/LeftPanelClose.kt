package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LeftPanelClose: ImageVector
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
                moveTo(663f, 580f)
                lineTo(663f, 380f)
                quadTo(663f, 370.08f, 653.5f, 366.54f)
                quadTo(644f, 363f, 637f, 370f)
                lineTo(548f, 459f)
                quadTo(539f, 468f, 539f, 480f)
                quadTo(539f, 492f, 548f, 501f)
                lineTo(637f, 590f)
                quadTo(644f, 597f, 653.5f, 593.46f)
                quadTo(663f, 589.92f, 663f, 580f)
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
        return _LeftPanelClose!!
    }

@Suppress("ObjectPropertyName")
private var _LeftPanelClose: ImageVector? = null
