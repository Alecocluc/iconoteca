package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Task: ImageVector
    get() {
        if (_Task != null) {
            return _Task!!
        }
        _Task = ImageVector.Builder(
            name = "Task",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(556f, 80f)
                quadTo(568f, 80f, 579.5f, 85f)
                quadTo(591f, 90f, 599f, 98f)
                lineTo(782f, 281f)
                quadTo(790f, 289f, 795f, 300.5f)
                quadTo(800f, 312f, 800f, 324f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(551f, 296f)
                quadTo(551f, 309f, 559.5f, 317.5f)
                quadTo(568f, 326f, 581f, 326f)
                lineTo(740f, 326f)
                lineTo(551f, 140f)
                lineTo(551f, 296f)
                close()
                moveTo(434f, 627f)
                lineTo(350f, 543f)
                quadTo(346f, 539f, 341f, 537f)
                quadTo(336f, 535f, 331f, 535f)
                quadTo(326f, 535f, 321f, 537.5f)
                quadTo(316f, 540f, 312f, 544f)
                quadTo(304f, 552f, 304f, 563.5f)
                quadTo(304f, 575f, 312f, 583f)
                lineTo(413f, 684f)
                quadTo(418f, 689f, 423f, 691f)
                quadTo(428f, 693f, 434f, 693f)
                quadTo(440f, 693f, 445f, 691f)
                quadTo(450f, 689f, 455f, 684f)
                lineTo(644f, 495f)
                quadTo(652f, 487f, 652f, 475.5f)
                quadTo(652f, 464f, 644f, 456f)
                quadTo(636f, 448f, 624.5f, 448f)
                quadTo(613f, 448f, 605f, 456f)
                lineTo(434f, 627f)
                close()
            }
        }.build()
        return _Task!!
    }

@Suppress("ObjectPropertyName")
private var _Task: ImageVector? = null
