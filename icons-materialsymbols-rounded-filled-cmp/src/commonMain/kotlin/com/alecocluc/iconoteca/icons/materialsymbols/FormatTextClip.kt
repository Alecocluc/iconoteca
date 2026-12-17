package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FormatTextClip: ImageVector
    get() {
        if (_FormatTextClip != null) {
            return _FormatTextClip!!
        }
        _FormatTextClip = ImageVector.Builder(
            name = "FormatTextClip",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168.5f, 791.37f)
                quadTo(160f, 782.75f, 160f, 770f)
                lineTo(160f, 190f)
                quadTo(160f, 177.25f, 168.68f, 168.62f)
                quadTo(177.35f, 160f, 190.18f, 160f)
                quadTo(203f, 160f, 211.5f, 168.62f)
                quadTo(220f, 177.25f, 220f, 190f)
                lineTo(220f, 770f)
                quadTo(220f, 782.75f, 211.32f, 791.37f)
                quadTo(202.65f, 800f, 189.82f, 800f)
                quadTo(177f, 800f, 168.5f, 791.37f)
                close()
                moveTo(748.5f, 791.37f)
                quadTo(740f, 782.75f, 740f, 770f)
                lineTo(740f, 510f)
                lineTo(350f, 510f)
                quadTo(337.25f, 510f, 328.63f, 501.32f)
                quadTo(320f, 492.65f, 320f, 479.82f)
                quadTo(320f, 467f, 328.63f, 458.5f)
                quadTo(337.25f, 450f, 350f, 450f)
                lineTo(740f, 450f)
                lineTo(740f, 190f)
                quadTo(740f, 177.25f, 748.68f, 168.62f)
                quadTo(757.35f, 160f, 770.18f, 160f)
                quadTo(783f, 160f, 791.5f, 168.62f)
                quadTo(800f, 177.25f, 800f, 190f)
                lineTo(800f, 770f)
                quadTo(800f, 782.75f, 791.32f, 791.37f)
                quadTo(782.65f, 800f, 769.82f, 800f)
                quadTo(757f, 800f, 748.5f, 791.37f)
                close()
            }
        }.build()
        return _FormatTextClip!!
    }

@Suppress("ObjectPropertyName")
private var _FormatTextClip: ImageVector? = null
