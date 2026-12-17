package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TopPanelClose: ImageVector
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
                moveTo(459f, 548f)
                lineTo(370f, 637f)
                quadTo(363f, 644f, 366.54f, 653.5f)
                quadTo(370.08f, 663f, 380f, 663f)
                lineTo(580f, 663f)
                quadTo(589.92f, 663f, 593.46f, 653.5f)
                quadTo(597f, 644f, 590f, 637f)
                lineTo(501f, 548f)
                quadTo(492f, 539f, 480f, 539f)
                quadTo(468f, 539f, 459f, 548f)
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
        return _TopPanelClose!!
    }

@Suppress("ObjectPropertyName")
private var _TopPanelClose: ImageVector? = null
