package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SignalWifiBad: ImageVector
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
                moveTo(480f, 840f)
                lineTo(0f, 360f)
                quadTo(99f, 266f, 221f, 213f)
                quadTo(343f, 160f, 480f, 160f)
                quadTo(617f, 160f, 739f, 213f)
                quadTo(861f, 266f, 960f, 360f)
                lineTo(827f, 493f)
                quadTo(810f, 487f, 792f, 484f)
                quadTo(774f, 481f, 756f, 482f)
                quadTo(671f, 484f, 611f, 544f)
                quadTo(551f, 604f, 549f, 689f)
                quadTo(548f, 707f, 551f, 725f)
                quadTo(554f, 743f, 560f, 760f)
                lineTo(480f, 840f)
                close()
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
            }
        }.build()
        return _SignalWifiBad!!
    }

@Suppress("ObjectPropertyName")
private var _SignalWifiBad: ImageVector? = null
