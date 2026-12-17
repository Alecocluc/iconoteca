package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ScubaDiving: ImageVector
    get() {
        if (_ScubaDiving != null) {
            return _ScubaDiving!!
        }
        _ScubaDiving = ImageVector.Builder(
            name = "ScubaDiving",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 920f)
                lineTo(96f, 884f)
                lineTo(205f, 738f)
                lineTo(251f, 543f)
                quadTo(256f, 522f, 269f, 507f)
                quadTo(282f, 492f, 304f, 485f)
                lineTo(687f, 368f)
                lineTo(771f, 192f)
                lineTo(883f, 80f)
                lineTo(920f, 117f)
                lineTo(819f, 227f)
                lineTo(752f, 414f)
                lineTo(556f, 551f)
                lineTo(318f, 626f)
                lineTo(257f, 769f)
                lineTo(144f, 920f)
                close()
                moveTo(113f, 593f)
                quadTo(83f, 593f, 61.5f, 571.5f)
                quadTo(40f, 550f, 40f, 520f)
                quadTo(40f, 490f, 61.5f, 468.5f)
                quadTo(83f, 447f, 113f, 447f)
                quadTo(143f, 447f, 164.5f, 468.5f)
                quadTo(186f, 490f, 186f, 520f)
                quadTo(186f, 550f, 164.5f, 571.5f)
                quadTo(143f, 593f, 113f, 593f)
                close()
                moveTo(333f, 427f)
                quadTo(313f, 433f, 295.5f, 422.5f)
                quadTo(278f, 412f, 272f, 392f)
                quadTo(267f, 372f, 276.5f, 354.5f)
                quadTo(286f, 337f, 306f, 331f)
                lineTo(489f, 276f)
                lineTo(515f, 373f)
                lineTo(333f, 427f)
                close()
            }
        }.build()
        return _ScubaDiving!!
    }

@Suppress("ObjectPropertyName")
private var _ScubaDiving: ImageVector? = null
