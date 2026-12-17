package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SwitchAccessShortcutAdd: ImageVector
    get() {
        if (_SwitchAccessShortcutAdd != null) {
            return _SwitchAccessShortcutAdd!!
        }
        _SwitchAccessShortcutAdd = ImageVector.Builder(
            name = "SwitchAccessShortcutAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(720f, 650f)
                lineTo(720f, 550f)
                lineTo(620f, 550f)
                lineTo(620f, 490f)
                lineTo(720f, 490f)
                lineTo(720f, 390f)
                lineTo(780f, 390f)
                lineTo(780f, 490f)
                lineTo(880f, 490f)
                lineTo(880f, 550f)
                lineTo(780f, 550f)
                lineTo(780f, 650f)
                lineTo(720f, 650f)
                close()
                moveTo(598f, 880f)
                quadTo(475f, 829f, 401.5f, 720f)
                quadTo(328f, 611f, 328f, 478f)
                quadTo(328f, 379.12f, 370f, 290.56f)
                quadTo(412f, 202f, 489f, 140f)
                lineTo(322f, 140f)
                lineTo(322f, 80f)
                lineTo(598f, 80f)
                lineTo(598f, 356f)
                lineTo(538f, 356f)
                lineTo(538f, 177f)
                quadTo(467f, 231f, 427.5f, 309.5f)
                quadTo(388f, 388f, 388f, 477f)
                quadTo(388f, 584.98f, 444.5f, 675.49f)
                quadTo(501f, 766f, 598f, 814f)
                lineTo(598f, 880f)
                close()
            }
        }.build()
        return _SwitchAccessShortcutAdd!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchAccessShortcutAdd: ImageVector? = null
