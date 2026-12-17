package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SwitchAccessShortcut: ImageVector
    get() {
        if (_SwitchAccessShortcut != null) {
            return _SwitchAccessShortcut!!
        }
        _SwitchAccessShortcut = ImageVector.Builder(
            name = "SwitchAccessShortcut",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(538f, 177f)
                quadTo(467f, 231f, 427.5f, 309.5f)
                quadTo(388f, 388f, 388f, 477f)
                quadTo(388f, 576f, 435.5f, 661f)
                quadTo(483f, 746f, 568f, 797f)
                quadTo(579f, 804f, 584.5f, 816.5f)
                quadTo(590f, 829f, 583f, 840f)
                quadTo(576f, 851f, 563f, 854f)
                quadTo(550f, 857f, 538f, 850f)
                quadTo(440f, 790f, 384f, 691.5f)
                quadTo(328f, 593f, 328f, 478f)
                quadTo(328f, 379f, 370f, 290.5f)
                quadTo(412f, 202f, 489f, 140f)
                lineTo(352f, 140f)
                quadTo(339f, 140f, 330.5f, 131.5f)
                quadTo(322f, 123f, 322f, 110f)
                quadTo(322f, 97f, 330.5f, 88.5f)
                quadTo(339f, 80f, 352f, 80f)
                lineTo(568f, 80f)
                quadTo(581f, 80f, 589.5f, 88.5f)
                quadTo(598f, 97f, 598f, 110f)
                lineTo(598f, 326f)
                quadTo(598f, 339f, 589.5f, 347.5f)
                quadTo(581f, 356f, 568f, 356f)
                quadTo(555f, 356f, 546.5f, 347.5f)
                quadTo(538f, 339f, 538f, 326f)
                lineTo(538f, 177f)
                close()
            }
        }.build()
        return _SwitchAccessShortcut!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchAccessShortcut: ImageVector? = null
