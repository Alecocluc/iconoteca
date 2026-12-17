package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SignalWifiBad: ImageVector
    get() {
        if (_SignalWifiBad != null) {
            return _SignalWifiBad!!
        }
        _SignalWifiBad = ImageVector.Builder(
            name = "SignalWifiBad",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(676f, 820f)
                lineTo(634f, 778f)
                lineTo(718f, 694f)
                lineTo(634f, 610f)
                lineTo(676f, 568f)
                lineTo(760f, 652f)
                lineTo(844f, 568f)
                lineTo(887f, 610f)
                lineTo(803f, 694f)
                lineTo(886f, 778f)
                lineTo(844f, 820f)
                lineTo(760f, 737f)
                lineTo(676f, 820f)
                close()
                moveTo(480f, 840f)
                lineTo(0f, 360f)
                quadTo(99f, 266f, 221f, 213f)
                quadTo(343f, 160f, 480f, 160f)
                quadTo(617f, 160f, 739f, 213f)
                quadTo(861f, 266f, 960f, 360f)
                lineTo(785f, 535f)
                lineTo(764.5f, 514.5f)
                lineTo(744f, 494f)
                lineTo(872f, 366f)
                quadTo(785f, 298f, 687.5f, 259f)
                quadTo(590f, 220f, 480f, 220f)
                quadTo(370f, 220f, 272.5f, 259f)
                quadTo(175f, 298f, 88f, 366f)
                lineTo(480f, 758f)
                lineTo(560f, 678f)
                lineTo(580.5f, 698.5f)
                lineTo(601f, 719f)
                lineTo(480f, 840f)
                close()
                moveTo(480f, 489f)
                close()
            }
        }.build()
        return _SignalWifiBad!!
    }

@Suppress("ObjectPropertyName")
private var _SignalWifiBad: ImageVector? = null
