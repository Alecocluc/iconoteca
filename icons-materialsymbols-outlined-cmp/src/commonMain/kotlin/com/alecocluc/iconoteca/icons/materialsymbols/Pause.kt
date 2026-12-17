package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Pause: ImageVector
    get() {
        if (_Pause != null) {
            return _Pause!!
        }
        _Pause = ImageVector.Builder(
            name = "Pause",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(525f, 760f)
                lineTo(525f, 200f)
                lineTo(760f, 200f)
                lineTo(760f, 760f)
                lineTo(525f, 760f)
                close()
                moveTo(200f, 760f)
                lineTo(200f, 200f)
                lineTo(435f, 200f)
                lineTo(435f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(585f, 700f)
                lineTo(700f, 700f)
                lineTo(700f, 260f)
                lineTo(585f, 260f)
                lineTo(585f, 700f)
                close()
                moveTo(260f, 700f)
                lineTo(375f, 700f)
                lineTo(375f, 260f)
                lineTo(260f, 260f)
                lineTo(260f, 700f)
                close()
                moveTo(260f, 260f)
                lineTo(260f, 700f)
                lineTo(260f, 260f)
                close()
                moveTo(585f, 260f)
                lineTo(585f, 700f)
                lineTo(585f, 260f)
                close()
            }
        }.build()
        return _Pause!!
    }

@Suppress("ObjectPropertyName")
private var _Pause: ImageVector? = null
