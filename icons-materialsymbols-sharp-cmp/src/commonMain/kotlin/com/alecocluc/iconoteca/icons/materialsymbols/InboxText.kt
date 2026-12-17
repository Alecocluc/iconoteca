package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.InboxText: ImageVector
    get() {
        if (_InboxText != null) {
            return _InboxText!!
        }
        _InboxText = ImageVector.Builder(
            name = "InboxText",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(277f, 484f)
                lineTo(683f, 484f)
                lineTo(683f, 424f)
                lineTo(277f, 424f)
                lineTo(277f, 484f)
                close()
                moveTo(277f, 340f)
                lineTo(683f, 340f)
                lineTo(683f, 280f)
                lineTo(277f, 280f)
                lineTo(277f, 340f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 644f)
                lineTo(634f, 644f)
                quadTo(608f, 684f, 566.5f, 705.5f)
                quadTo(525f, 727f, 480f, 727f)
                quadTo(435f, 727f, 393.5f, 705.5f)
                quadTo(352f, 684f, 326f, 644f)
                lineTo(180f, 644f)
                lineTo(180f, 780f)
                close()
                moveTo(554f, 643.5f)
                quadTo(587f, 620f, 610f, 584f)
                lineTo(780f, 584f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 584f)
                lineTo(350f, 584f)
                quadTo(373f, 620f, 406.25f, 643.5f)
                quadTo(439.49f, 667f, 480.25f, 667f)
                quadTo(521f, 667f, 554f, 643.5f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _InboxText!!
    }

@Suppress("ObjectPropertyName")
private var _InboxText: ImageVector? = null
