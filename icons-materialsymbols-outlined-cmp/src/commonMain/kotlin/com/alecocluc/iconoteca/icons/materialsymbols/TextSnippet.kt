package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TextSnippet: ImageVector
    get() {
        if (_TextSnippet != null) {
            return _TextSnippet!!
        }
        _TextSnippet = ImageVector.Builder(
            name = "TextSnippet",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 405f)
                lineTo(555f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(580f, 120f)
                lineTo(840f, 380f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(279f, 669f)
                lineTo(681f, 669f)
                lineTo(681f, 609f)
                lineTo(279f, 609f)
                lineTo(279f, 669f)
                close()
                moveTo(279f, 510f)
                lineTo(681f, 510f)
                lineTo(681f, 450f)
                lineTo(279f, 450f)
                lineTo(279f, 510f)
                close()
                moveTo(279f, 351f)
                lineTo(555f, 351f)
                lineTo(555f, 291f)
                lineTo(279f, 291f)
                lineTo(279f, 351f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _TextSnippet!!
    }

@Suppress("ObjectPropertyName")
private var _TextSnippet: ImageVector? = null
