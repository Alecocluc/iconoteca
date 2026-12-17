package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ClosedCaptionDisabled: ImageVector
    get() {
        if (_ClosedCaptionDisabled != null) {
            return _ClosedCaptionDisabled!!
        }
        _ClosedCaptionDisabled = ImageVector.Builder(
            name = "ClosedCaptionDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(361f, 361f)
                lineTo(411f, 411f)
                lineTo(290f, 411f)
                lineTo(290f, 549f)
                lineTo(392f, 549f)
                lineTo(392f, 527f)
                lineTo(442f, 527f)
                lineTo(442f, 599f)
                lineTo(240f, 599f)
                lineTo(240f, 361f)
                lineTo(361f, 361f)
                close()
                moveTo(246f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 754f)
                lineTo(780f, 694f)
                lineTo(780f, 220f)
                lineTo(306f, 220f)
                lineTo(246f, 160f)
                close()
                moveTo(721f, 527f)
                lineTo(721f, 599f)
                lineTo(685f, 599f)
                lineTo(635f, 549f)
                lineTo(671f, 549f)
                lineTo(671f, 527f)
                lineTo(721f, 527f)
                close()
                moveTo(671f, 433f)
                lineTo(671f, 411f)
                lineTo(569f, 411f)
                lineTo(569f, 483f)
                lineTo(519f, 433f)
                lineTo(519f, 361f)
                lineTo(721f, 361f)
                lineTo(721f, 433f)
                lineTo(671f, 433f)
                close()
                moveTo(543f, 457f)
                close()
                moveTo(417f, 503f)
                close()
                moveTo(163f, 163f)
                lineTo(220f, 220f)
                lineTo(180f, 220f)
                lineTo(180f, 740f)
                lineTo(654f, 740f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                lineTo(714f, 800f)
                lineTo(120f, 800f)
                lineTo(120f, 163f)
                lineTo(163f, 163f)
                close()
            }
        }.build()
        return _ClosedCaptionDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaptionDisabled: ImageVector? = null
