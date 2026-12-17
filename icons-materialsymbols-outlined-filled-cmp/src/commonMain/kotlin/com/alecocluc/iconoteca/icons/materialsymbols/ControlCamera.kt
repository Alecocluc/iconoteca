package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ControlCamera: ImageVector
    get() {
        if (_ControlCamera != null) {
            return _ControlCamera!!
        }
        _ControlCamera = ImageVector.Builder(
            name = "ControlCamera",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 585f)
                quadTo(436f, 585f, 405.5f, 554.5f)
                quadTo(375f, 524f, 375f, 480f)
                quadTo(375f, 436f, 405.5f, 405.5f)
                quadTo(436f, 375f, 480f, 375f)
                quadTo(524f, 375f, 554.5f, 405.5f)
                quadTo(585f, 436f, 585f, 480f)
                quadTo(585f, 524f, 554.5f, 554.5f)
                quadTo(524f, 585f, 480f, 585f)
                close()
                moveTo(479f, 881f)
                lineTo(301f, 702f)
                lineTo(343f, 660f)
                lineTo(478f, 796f)
                lineTo(615f, 659f)
                lineTo(658f, 702f)
                lineTo(479f, 881f)
                close()
                moveTo(258f, 660f)
                lineTo(79f, 482f)
                lineTo(258f, 303f)
                lineTo(300f, 345f)
                lineTo(164f, 481f)
                lineTo(301f, 617f)
                lineTo(258f, 660f)
                close()
                moveTo(342f, 303f)
                lineTo(300f, 260f)
                lineTo(478f, 82f)
                lineTo(657f, 260f)
                lineTo(615f, 302f)
                lineTo(479f, 166f)
                lineTo(342f, 303f)
                close()
                moveTo(700f, 660f)
                lineTo(658f, 617f)
                lineTo(793f, 482f)
                lineTo(657f, 345f)
                lineTo(700f, 302f)
                lineTo(879f, 481f)
                lineTo(700f, 660f)
                close()
            }
        }.build()
        return _ControlCamera!!
    }

@Suppress("ObjectPropertyName")
private var _ControlCamera: ImageVector? = null
