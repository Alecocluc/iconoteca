package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatTextClip: ImageVector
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
                moveTo(160f, 800f)
                lineTo(160f, 160f)
                lineTo(220f, 160f)
                lineTo(220f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(740f, 800f)
                lineTo(740f, 510f)
                lineTo(320f, 510f)
                lineTo(320f, 450f)
                lineTo(740f, 450f)
                lineTo(740f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 800f)
                lineTo(740f, 800f)
                close()
            }
        }.build()
        return _FormatTextClip!!
    }

@Suppress("ObjectPropertyName")
private var _FormatTextClip: ImageVector? = null
