package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Mp: ImageVector
    get() {
        if (_Mp != null) {
            return _Mp!!
        }
        _Mp = ImageVector.Builder(
            name = "Mp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(233f, 600f)
                lineTo(283f, 600f)
                lineTo(283f, 410f)
                lineTo(340f, 410f)
                lineTo(340f, 537f)
                lineTo(390f, 537f)
                lineTo(390f, 410f)
                lineTo(446f, 410f)
                lineTo(446f, 600f)
                lineTo(496f, 600f)
                lineTo(496f, 394f)
                quadTo(496f, 379.55f, 486.51f, 369.78f)
                quadTo(477.02f, 360f, 463f, 360f)
                lineTo(266f, 360f)
                quadTo(251.98f, 360f, 242.49f, 369.78f)
                quadTo(233f, 379.55f, 233f, 394f)
                lineTo(233f, 600f)
                close()
                moveTo(550f, 600f)
                lineTo(600f, 600f)
                lineTo(600f, 537f)
                lineTo(693f, 537f)
                quadTo(707.03f, 537f, 716.51f, 527.51f)
                quadTo(726f, 518.02f, 726f, 504f)
                lineTo(726f, 394f)
                quadTo(726f, 379.55f, 716.51f, 369.78f)
                quadTo(707.03f, 360f, 693f, 360f)
                lineTo(550f, 360f)
                lineTo(550f, 600f)
                close()
                moveTo(600f, 487f)
                lineTo(600f, 410f)
                lineTo(676f, 410f)
                lineTo(676f, 487f)
                lineTo(600f, 487f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _Mp!!
    }

@Suppress("ObjectPropertyName")
private var _Mp: ImageVector? = null
