package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ToggleOff: ImageVector
    get() {
        if (_ToggleOff != null) {
            return _ToggleOff!!
        }
        _ToggleOff = ImageVector.Builder(
            name = "ToggleOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 720f)
                quadTo(180f, 720f, 110f, 650f)
                quadTo(40f, 580f, 40f, 480f)
                quadTo(40f, 380f, 110f, 310f)
                quadTo(180f, 240f, 280f, 240f)
                lineTo(680f, 240f)
                quadTo(780f, 240f, 850f, 310f)
                quadTo(920f, 380f, 920f, 480f)
                quadTo(920f, 580f, 850f, 650f)
                quadTo(780f, 720f, 680f, 720f)
                lineTo(280f, 720f)
                close()
                moveTo(350.5f, 551.56f)
                quadTo(380f, 522.12f, 380f, 480.06f)
                quadTo(380f, 438f, 350.56f, 408.5f)
                quadTo(321.12f, 379f, 279.06f, 379f)
                quadTo(237f, 379f, 207.5f, 408.44f)
                quadTo(178f, 437.88f, 178f, 479.94f)
                quadTo(178f, 522f, 207.44f, 551.5f)
                quadTo(236.88f, 581f, 278.94f, 581f)
                quadTo(321f, 581f, 350.5f, 551.56f)
                close()
            }
        }.build()
        return _ToggleOff!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleOff: ImageVector? = null
