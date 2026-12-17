package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatTextOverflow: ImageVector
    get() {
        if (_FormatTextOverflow != null) {
            return _FormatTextOverflow!!
        }
        _FormatTextOverflow = ImageVector.Builder(
            name = "FormatTextOverflow",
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
                moveTo(672f, 607f)
                lineTo(630f, 565f)
                lineTo(685f, 510f)
                lineTo(320f, 510f)
                lineTo(320f, 450f)
                lineTo(685f, 450f)
                lineTo(630f, 395f)
                lineTo(672f, 353f)
                lineTo(800f, 480f)
                lineTo(672f, 607f)
                close()
                moveTo(500f, 800f)
                lineTo(500f, 610f)
                lineTo(560f, 610f)
                lineTo(560f, 800f)
                lineTo(500f, 800f)
                close()
                moveTo(500f, 350f)
                lineTo(500f, 160f)
                lineTo(560f, 160f)
                lineTo(560f, 350f)
                lineTo(500f, 350f)
                close()
            }
        }.build()
        return _FormatTextOverflow!!
    }

@Suppress("ObjectPropertyName")
private var _FormatTextOverflow: ImageVector? = null
