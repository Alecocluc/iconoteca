package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PowerSettingsNew: ImageVector
    get() {
        if (_PowerSettingsNew != null) {
            return _PowerSettingsNew!!
        }
        _PowerSettingsNew = ImageVector.Builder(
            name = "PowerSettingsNew",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 396f, 112f, 323.5f)
                quadTo(144f, 251f, 198f, 197f)
                lineTo(240f, 239f)
                quadTo(193f, 285f, 166.5f, 347f)
                quadTo(140f, 409f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 409f, 794f, 347f)
                quadTo(768f, 285f, 721f, 239f)
                lineTo(763f, 197f)
                quadTo(817f, 251f, 848.5f, 323.5f)
                quadTo(880f, 396f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(450f, 520f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 520f)
                lineTo(450f, 520f)
                close()
            }
        }.build()
        return _PowerSettingsNew!!
    }

@Suppress("ObjectPropertyName")
private var _PowerSettingsNew: ImageVector? = null
