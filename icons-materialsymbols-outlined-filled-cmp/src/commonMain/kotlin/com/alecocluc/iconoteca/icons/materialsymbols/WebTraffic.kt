package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WebTraffic: ImageVector
    get() {
        if (_WebTraffic != null) {
            return _WebTraffic!!
        }
        _WebTraffic = ImageVector.Builder(
            name = "WebTraffic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(121f, 487f)
                lineTo(121f, 427f)
                lineTo(247f, 427f)
                lineTo(247f, 487f)
                lineTo(121f, 487f)
                close()
                moveTo(235f, 718f)
                lineTo(195f, 678f)
                lineTo(283f, 590f)
                lineTo(323f, 630f)
                lineTo(235f, 718f)
                close()
                moveTo(283f, 321f)
                lineTo(195f, 233f)
                lineTo(235f, 193f)
                lineTo(323f, 281f)
                lineTo(283f, 321f)
                close()
                moveTo(740f, 801f)
                lineTo(552f, 613f)
                lineTo(508f, 749f)
                lineTo(404f, 389f)
                lineTo(756f, 500f)
                lineTo(618f, 549f)
                lineTo(805f, 736f)
                lineTo(740f, 801f)
                close()
                moveTo(437f, 246f)
                lineTo(437f, 120f)
                lineTo(497f, 120f)
                lineTo(497f, 246f)
                lineTo(437f, 246f)
                close()
                moveTo(651f, 321f)
                lineTo(611f, 281f)
                lineTo(699f, 193f)
                lineTo(739f, 233f)
                lineTo(651f, 321f)
                close()
            }
        }.build()
        return _WebTraffic!!
    }

@Suppress("ObjectPropertyName")
private var _WebTraffic: ImageVector? = null
