package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Upload2: ImageVector
    get() {
        if (_Upload2 != null) {
            return _Upload2!!
        }
        _Upload2 = ImageVector.Builder(
            name = "Upload2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 820f)
                lineTo(770f, 820f)
                quadTo(783f, 820f, 791.5f, 828.5f)
                quadTo(800f, 837f, 800f, 850f)
                quadTo(800f, 863f, 791.5f, 871.5f)
                quadTo(783f, 880f, 770f, 880f)
                lineTo(190f, 880f)
                quadTo(177f, 880f, 168.5f, 871.5f)
                quadTo(160f, 863f, 160f, 850f)
                quadTo(160f, 837f, 168.5f, 828.5f)
                quadTo(177f, 820f, 190f, 820f)
                close()
                moveTo(390f, 720f)
                quadTo(377f, 720f, 368.5f, 711.5f)
                quadTo(360f, 703f, 360f, 690f)
                lineTo(360f, 440f)
                lineTo(260f, 440f)
                quadTo(241f, 440f, 233.5f, 423.5f)
                quadTo(226f, 407f, 237f, 392f)
                lineTo(456f, 110f)
                quadTo(461f, 104f, 467f, 101.5f)
                quadTo(473f, 99f, 480f, 99f)
                quadTo(487f, 99f, 493f, 101.5f)
                quadTo(499f, 104f, 504f, 110f)
                lineTo(722f, 392f)
                quadTo(733f, 407f, 725.5f, 423.5f)
                quadTo(718f, 440f, 699f, 440f)
                lineTo(600f, 440f)
                lineTo(600f, 690f)
                quadTo(600f, 703f, 591.5f, 711.5f)
                quadTo(583f, 720f, 570f, 720f)
                lineTo(390f, 720f)
                close()
                moveTo(420f, 660f)
                lineTo(540f, 660f)
                lineTo(540f, 363f)
                lineTo(624f, 363f)
                lineTo(480f, 178f)
                lineTo(336f, 363f)
                lineTo(420f, 363f)
                lineTo(420f, 660f)
                close()
                moveTo(480f, 363f)
                close()
            }
        }.build()
        return _Upload2!!
    }

@Suppress("ObjectPropertyName")
private var _Upload2: ImageVector? = null
