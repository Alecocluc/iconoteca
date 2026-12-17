package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.EventList: ImageVector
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
                moveTo(110f, 710f)
                quadTo(97.25f, 710f, 88.63f, 701.32f)
                quadTo(80f, 692.65f, 80f, 679.82f)
                quadTo(80f, 667f, 88.63f, 658.5f)
                quadTo(97.25f, 650f, 110f, 650f)
                lineTo(410f, 650f)
                quadTo(422.75f, 650f, 431.38f, 658.68f)
                quadTo(440f, 667.35f, 440f, 680.18f)
                quadTo(440f, 693f, 431.38f, 701.5f)
                quadTo(422.75f, 710f, 410f, 710f)
                lineTo(110f, 710f)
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
                moveTo(110f, 310f)
                quadTo(97.25f, 310f, 88.63f, 301.32f)
                quadTo(80f, 292.65f, 80f, 279.82f)
                quadTo(80f, 267f, 88.63f, 258.5f)
                quadTo(97.25f, 250f, 110f, 250f)
                lineTo(410f, 250f)
                quadTo(422.75f, 250f, 431.38f, 258.68f)
                quadTo(440f, 267.35f, 440f, 280.18f)
                quadTo(440f, 293f, 431.38f, 301.5f)
                quadTo(422.75f, 310f, 410f, 310f)
                lineTo(110f, 310f)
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
