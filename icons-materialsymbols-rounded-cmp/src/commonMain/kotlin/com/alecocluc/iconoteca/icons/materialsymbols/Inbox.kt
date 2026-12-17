package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Inbox: ImageVector
    get() {
        if (_Inbox != null) {
            return _Inbox!!
        }
        _Inbox = ImageVector.Builder(
            name = "Inbox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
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
                moveTo(480.02f, 667f)
                quadTo(515f, 667f, 544.5f, 649.5f)
                quadTo(574f, 632f, 591f, 601f)
                quadTo(598f, 591f, 609.5f, 587.5f)
                quadTo(621f, 584f, 633f, 584f)
                lineTo(780f, 584f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 584f)
                lineTo(327f, 584f)
                quadTo(339f, 584f, 350.5f, 587.5f)
                quadTo(362f, 591f, 369f, 601f)
                quadTo(386f, 632f, 415.52f, 649.5f)
                quadTo(445.03f, 667f, 480.02f, 667f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Inbox!!
    }

@Suppress("ObjectPropertyName")
private var _Inbox: ImageVector? = null
