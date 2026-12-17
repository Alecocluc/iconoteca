package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MusicNoteAdd: ImageVector
    get() {
        if (_MusicNoteAdd != null) {
            return _MusicNoteAdd!!
        }
        _MusicNoteAdd = ImageVector.Builder(
            name = "MusicNoteAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(369.5f, 796.5f)
                quadTo(326f, 753f, 326f, 690f)
                quadTo(326f, 627f, 369.5f, 583.5f)
                quadTo(413f, 540f, 476f, 540f)
                quadTo(504f, 540f, 526.5f, 548f)
                quadTo(549f, 556f, 566f, 570f)
                lineTo(566f, 150f)
                quadTo(566f, 137.25f, 574.63f, 128.62f)
                quadTo(583.25f, 120f, 596f, 120f)
                lineTo(770f, 120f)
                quadTo(782.75f, 120f, 791.38f, 128.62f)
                quadTo(800f, 137.25f, 800f, 150f)
                lineTo(800f, 225f)
                quadTo(800f, 237.75f, 791.38f, 246.37f)
                quadTo(782.75f, 255f, 770f, 255f)
                lineTo(626f, 255f)
                lineTo(626f, 690f)
                quadTo(626f, 753f, 582.5f, 796.5f)
                quadTo(539f, 840f, 476f, 840f)
                quadTo(413f, 840f, 369.5f, 796.5f)
                close()
                moveTo(290f, 310f)
                lineTo(190f, 310f)
                quadTo(177.25f, 310f, 168.63f, 301.32f)
                quadTo(160f, 292.65f, 160f, 279.82f)
                quadTo(160f, 267f, 168.63f, 258.5f)
                quadTo(177.25f, 250f, 190f, 250f)
                lineTo(290f, 250f)
                lineTo(290f, 150f)
                quadTo(290f, 137.25f, 298.68f, 128.62f)
                quadTo(307.35f, 120f, 320.18f, 120f)
                quadTo(333f, 120f, 341.5f, 128.62f)
                quadTo(350f, 137.25f, 350f, 150f)
                lineTo(350f, 250f)
                lineTo(450f, 250f)
                quadTo(462.75f, 250f, 471.38f, 258.68f)
                quadTo(480f, 267.35f, 480f, 280.18f)
                quadTo(480f, 293f, 471.38f, 301.5f)
                quadTo(462.75f, 310f, 450f, 310f)
                lineTo(350f, 310f)
                lineTo(350f, 410f)
                quadTo(350f, 422.75f, 341.32f, 431.37f)
                quadTo(332.65f, 440f, 319.82f, 440f)
                quadTo(307f, 440f, 298.5f, 431.37f)
                quadTo(290f, 422.75f, 290f, 410f)
                lineTo(290f, 310f)
                close()
            }
        }.build()
        return _MusicNoteAdd!!
    }

@Suppress("ObjectPropertyName")
private var _MusicNoteAdd: ImageVector? = null
