package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatStrikethrough: ImageVector
    get() {
        if (_FormatStrikethrough != null) {
            return _FormatStrikethrough!!
        }
        _FormatStrikethrough = ImageVector.Builder(
            name = "FormatStrikethrough",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 550f)
                lineTo(80f, 490f)
                lineTo(880f, 490f)
                lineTo(880f, 550f)
                lineTo(80f, 550f)
                close()
                moveTo(430f, 430f)
                lineTo(430f, 260f)
                lineTo(200f, 260f)
                lineTo(200f, 160f)
                lineTo(760f, 160f)
                lineTo(760f, 260f)
                lineTo(530f, 260f)
                lineTo(530f, 430f)
                lineTo(430f, 430f)
                close()
                moveTo(430f, 800f)
                lineTo(430f, 610f)
                lineTo(530f, 610f)
                lineTo(530f, 800f)
                lineTo(430f, 800f)
                close()
            }
        }.build()
        return _FormatStrikethrough!!
    }

@Suppress("ObjectPropertyName")
private var _FormatStrikethrough: ImageVector? = null
