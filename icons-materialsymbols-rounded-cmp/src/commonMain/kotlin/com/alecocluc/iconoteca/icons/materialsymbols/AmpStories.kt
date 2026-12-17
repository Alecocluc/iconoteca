package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AmpStories: ImageVector
    get() {
        if (_AmpStories != null) {
            return _AmpStories!!
        }
        _AmpStories = ImageVector.Builder(
            name = "AmpStories",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 800f)
                quadTo(297f, 800f, 288.5f, 791.5f)
                quadTo(280f, 783f, 280f, 770f)
                lineTo(280f, 190f)
                quadTo(280f, 177f, 288.5f, 168.5f)
                quadTo(297f, 160f, 310f, 160f)
                lineTo(650f, 160f)
                quadTo(663f, 160f, 671.5f, 168.5f)
                quadTo(680f, 177f, 680f, 190f)
                lineTo(680f, 770f)
                quadTo(680f, 783f, 671.5f, 791.5f)
                quadTo(663f, 800f, 650f, 800f)
                lineTo(310f, 800f)
                close()
                moveTo(120f, 690f)
                lineTo(120f, 269f)
                quadTo(120f, 257f, 129f, 248.5f)
                quadTo(138f, 240f, 150f, 240f)
                quadTo(163f, 240f, 171.5f, 248.5f)
                quadTo(180f, 257f, 180f, 270f)
                lineTo(180f, 691f)
                quadTo(180f, 703f, 171f, 711.5f)
                quadTo(162f, 720f, 150f, 720f)
                quadTo(137f, 720f, 128.5f, 711.5f)
                quadTo(120f, 703f, 120f, 690f)
                close()
                moveTo(780f, 690f)
                lineTo(780f, 269f)
                quadTo(780f, 257f, 789f, 248.5f)
                quadTo(798f, 240f, 810f, 240f)
                quadTo(823f, 240f, 831.5f, 248.5f)
                quadTo(840f, 257f, 840f, 270f)
                lineTo(840f, 691f)
                quadTo(840f, 703f, 831f, 711.5f)
                quadTo(822f, 720f, 810f, 720f)
                quadTo(797f, 720f, 788.5f, 711.5f)
                quadTo(780f, 703f, 780f, 690f)
                close()
                moveTo(340f, 740f)
                lineTo(620f, 740f)
                lineTo(620f, 220f)
                lineTo(340f, 220f)
                lineTo(340f, 740f)
                close()
                moveTo(340f, 740f)
                lineTo(340f, 220f)
                lineTo(340f, 740f)
                close()
            }
        }.build()
        return _AmpStories!!
    }

@Suppress("ObjectPropertyName")
private var _AmpStories: ImageVector? = null
