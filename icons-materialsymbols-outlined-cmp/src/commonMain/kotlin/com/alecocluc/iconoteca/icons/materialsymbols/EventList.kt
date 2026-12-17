package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EventList: ImageVector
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
                moveTo(640f, 840f)
                quadTo(607f, 840f, 583.5f, 816.5f)
                quadTo(560f, 793f, 560f, 760f)
                lineTo(560f, 600f)
                quadTo(560f, 567f, 583.5f, 543.5f)
                quadTo(607f, 520f, 640f, 520f)
                lineTo(800f, 520f)
                quadTo(833f, 520f, 856.5f, 543.5f)
                quadTo(880f, 567f, 880f, 600f)
                lineTo(880f, 760f)
                quadTo(880f, 793f, 856.5f, 816.5f)
                quadTo(833f, 840f, 800f, 840f)
                lineTo(640f, 840f)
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
                moveTo(640f, 440f)
                quadTo(607f, 440f, 583.5f, 416.5f)
                quadTo(560f, 393f, 560f, 360f)
                lineTo(560f, 200f)
                quadTo(560f, 167f, 583.5f, 143.5f)
                quadTo(607f, 120f, 640f, 120f)
                lineTo(800f, 120f)
                quadTo(833f, 120f, 856.5f, 143.5f)
                quadTo(880f, 167f, 880f, 200f)
                lineTo(880f, 360f)
                quadTo(880f, 393f, 856.5f, 416.5f)
                quadTo(833f, 440f, 800f, 440f)
                lineTo(640f, 440f)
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
