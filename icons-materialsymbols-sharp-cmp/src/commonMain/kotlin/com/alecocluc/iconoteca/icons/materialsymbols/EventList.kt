package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EventList: ImageVector
    get() {
        if (_EventList != null) {
            return _EventList!!
        }
        _EventList = ImageVector.Builder(
            name = "EventList",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(560f, 840f)
                lineTo(560f, 520f)
                lineTo(880f, 520f)
                lineTo(880f, 840f)
                lineTo(560f, 840f)
                close()
                moveTo(620f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 580f)
                lineTo(620f, 580f)
                lineTo(620f, 780f)
                close()
                moveTo(80f, 710f)
                lineTo(80f, 650f)
                lineTo(440f, 650f)
                lineTo(440f, 710f)
                lineTo(80f, 710f)
                close()
                moveTo(560f, 440f)
                lineTo(560f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 440f)
                lineTo(560f, 440f)
                close()
                moveTo(620f, 380f)
                lineTo(820f, 380f)
                lineTo(820f, 180f)
                lineTo(620f, 180f)
                lineTo(620f, 380f)
                close()
                moveTo(80f, 310f)
                lineTo(80f, 250f)
                lineTo(440f, 250f)
                lineTo(440f, 310f)
                lineTo(80f, 310f)
                close()
                moveTo(720f, 680f)
                close()
                moveTo(720f, 280f)
                close()
            }
        }.build()
        return _EventList!!
    }

@Suppress("ObjectPropertyName")
private var _EventList: ImageVector? = null
