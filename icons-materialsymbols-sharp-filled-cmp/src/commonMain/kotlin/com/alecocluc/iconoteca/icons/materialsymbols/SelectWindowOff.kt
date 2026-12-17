package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SelectWindowOff: ImageVector
    get() {
        if (_SelectWindowOff != null) {
            return _SelectWindowOff!!
        }
        _SelectWindowOff = ImageVector.Builder(
            name = "SelectWindowOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(407f, 493f)
                lineTo(140f, 493f)
                lineTo(140f, 820f)
                lineTo(646f, 820f)
                lineTo(646f, 646f)
                lineTo(706f, 706f)
                lineTo(706f, 880f)
                lineTo(80f, 880f)
                lineTo(80f, 373f)
                lineTo(255f, 373f)
                lineTo(255f, 341f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(706f, 620f)
                lineTo(646f, 560f)
                lineTo(646f, 493f)
                lineTo(579f, 493f)
                lineTo(459f, 373f)
                lineTo(706f, 373f)
                lineTo(706f, 527f)
                lineTo(820f, 527f)
                lineTo(820f, 200f)
                lineTo(315f, 200f)
                lineTo(315f, 229f)
                lineTo(255f, 169f)
                lineTo(255f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 587f)
                lineTo(706f, 587f)
                lineTo(706f, 620f)
                close()
            }
        }.build()
        return _SelectWindowOff!!
    }

@Suppress("ObjectPropertyName")
private var _SelectWindowOff: ImageVector? = null
