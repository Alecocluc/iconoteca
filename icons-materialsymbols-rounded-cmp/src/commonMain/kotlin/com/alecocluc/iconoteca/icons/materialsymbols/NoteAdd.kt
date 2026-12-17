package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.NoteAdd: ImageVector
    get() {
        if (_NoteAdd != null) {
            return _NoteAdd!!
        }
        _NoteAdd = ImageVector.Builder(
            name = "NoteAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 597f)
                lineTo(450f, 696f)
                quadTo(450f, 708.75f, 458.68f, 717.37f)
                quadTo(467.35f, 726f, 480.18f, 726f)
                quadTo(493f, 726f, 501.5f, 717.37f)
                quadTo(510f, 708.75f, 510f, 696f)
                lineTo(510f, 597f)
                lineTo(610f, 597f)
                quadTo(622.75f, 597f, 631.38f, 588.32f)
                quadTo(640f, 579.65f, 640f, 566.82f)
                quadTo(640f, 554f, 631.38f, 545.5f)
                quadTo(622.75f, 537f, 610f, 537f)
                lineTo(510f, 537f)
                lineTo(510f, 437f)
                quadTo(510f, 424.25f, 501.32f, 415.62f)
                quadTo(492.65f, 407f, 479.82f, 407f)
                quadTo(467f, 407f, 458.5f, 415.62f)
                quadTo(450f, 424.25f, 450f, 437f)
                lineTo(450f, 537f)
                lineTo(350f, 537f)
                quadTo(337.25f, 537f, 328.63f, 545.68f)
                quadTo(320f, 554.35f, 320f, 567.18f)
                quadTo(320f, 580f, 328.63f, 588.5f)
                quadTo(337.25f, 597f, 350f, 597f)
                lineTo(450f, 597f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(556f, 80f)
                quadTo(568.44f, 80f, 579.72f, 85f)
                quadTo(591f, 90f, 599f, 98f)
                lineTo(782f, 281f)
                quadTo(790f, 289f, 795f, 300.28f)
                quadTo(800f, 311.56f, 800f, 324f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(551f, 296f)
                lineTo(551f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 326f)
                lineTo(581f, 326f)
                quadTo(568.25f, 326f, 559.63f, 317.37f)
                quadTo(551f, 308.75f, 551f, 296f)
                close()
                moveTo(220f, 140f)
                lineTo(220f, 326f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(220f, 140f)
                close()
            }
        }.build()
        return _NoteAdd!!
    }

@Suppress("ObjectPropertyName")
private var _NoteAdd: ImageVector? = null
