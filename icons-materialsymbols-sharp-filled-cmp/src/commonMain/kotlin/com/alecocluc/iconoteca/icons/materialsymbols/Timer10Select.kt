package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Timer10Select: ImageVector
    get() {
        if (_Timer10Select != null) {
            return _Timer10Select!!
        }
        _Timer10Select = ImageVector.Builder(
            name = "Timer10Select",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(367f, 680f)
                lineTo(544f, 680f)
                lineTo(544f, 280f)
                lineTo(367f, 280f)
                lineTo(367f, 680f)
                close()
                moveTo(287f, 760f)
                lineTo(287f, 200f)
                lineTo(624f, 200f)
                lineTo(624f, 760f)
                lineTo(287f, 760f)
                close()
                moveTo(127f, 760f)
                lineTo(127f, 280f)
                lineTo(40f, 280f)
                lineTo(40f, 200f)
                lineTo(207f, 200f)
                lineTo(207f, 760f)
                lineTo(127f, 760f)
                close()
                moveTo(694f, 760f)
                lineTo(694f, 700f)
                lineTo(860f, 700f)
                lineTo(860f, 630f)
                lineTo(694f, 630f)
                lineTo(694f, 440f)
                lineTo(920f, 440f)
                lineTo(920f, 500f)
                lineTo(754f, 500f)
                lineTo(754f, 570f)
                lineTo(920f, 570f)
                lineTo(920f, 760f)
                lineTo(694f, 760f)
                close()
            }
        }.build()
        return _Timer10Select!!
    }

@Suppress("ObjectPropertyName")
private var _Timer10Select: ImageVector? = null
