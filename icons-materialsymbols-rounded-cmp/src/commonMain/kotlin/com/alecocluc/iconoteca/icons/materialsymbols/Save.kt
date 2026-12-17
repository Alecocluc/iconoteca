package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Save: ImageVector
    get() {
        if (_Save != null) {
            return _Save!!
        }
        _Save = ImageVector.Builder(
            name = "Save",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(658f, 120f)
                quadTo(670.44f, 120f, 681.72f, 125f)
                quadTo(693f, 130f, 701f, 138f)
                lineTo(822f, 259f)
                quadTo(830f, 267f, 835f, 278.28f)
                quadTo(840f, 289.56f, 840f, 302f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(780f, 304f)
                lineTo(656f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 304f)
                close()
                moveTo(553.5f, 684.74f)
                quadTo(584f, 654.47f, 584f, 611.24f)
                quadTo(584f, 568f, 553.74f, 537.5f)
                quadTo(523.47f, 507f, 480.24f, 507f)
                quadTo(437f, 507f, 406.5f, 537.26f)
                quadTo(376f, 567.53f, 376f, 610.76f)
                quadTo(376f, 654f, 406.26f, 684.5f)
                quadTo(436.53f, 715f, 479.76f, 715f)
                quadTo(523f, 715f, 553.5f, 684.74f)
                close()
                moveTo(263f, 376f)
                lineTo(561f, 376f)
                quadTo(573.75f, 376f, 582.38f, 367.37f)
                quadTo(591f, 358.75f, 591f, 346f)
                lineTo(591f, 263f)
                quadTo(591f, 250.25f, 582.38f, 241.62f)
                quadTo(573.75f, 233f, 561f, 233f)
                lineTo(263f, 233f)
                quadTo(250.25f, 233f, 241.63f, 241.62f)
                quadTo(233f, 250.25f, 233f, 263f)
                lineTo(233f, 346f)
                quadTo(233f, 358.75f, 241.63f, 367.37f)
                quadTo(250.25f, 376f, 263f, 376f)
                close()
                moveTo(180f, 304f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 304f)
                close()
            }
        }.build()
        return _Save!!
    }

@Suppress("ObjectPropertyName")
private var _Save: ImageVector? = null
