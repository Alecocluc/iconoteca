package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PanZoom: ImageVector
    get() {
        if (_PanZoom != null) {
            return _PanZoom!!
        }
        _PanZoom = ImageVector.Builder(
            name = "PanZoom",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223f, 780f)
                lineTo(320f, 780f)
                quadTo(333f, 780f, 341.5f, 788.5f)
                quadTo(350f, 797f, 350f, 810f)
                quadTo(350f, 823f, 341.5f, 831.5f)
                quadTo(333f, 840f, 320f, 840f)
                lineTo(150f, 840f)
                quadTo(137f, 840f, 128.5f, 831.5f)
                quadTo(120f, 823f, 120f, 810f)
                lineTo(120f, 640f)
                quadTo(120f, 627f, 128.5f, 618.5f)
                quadTo(137f, 610f, 150f, 610f)
                quadTo(163f, 610f, 171.5f, 618.5f)
                quadTo(180f, 627f, 180f, 640f)
                lineTo(180f, 737f)
                lineTo(307f, 610f)
                quadTo(316f, 601f, 328.5f, 601f)
                quadTo(341f, 601f, 350f, 610f)
                quadTo(359f, 619f, 359f, 631.5f)
                quadTo(359f, 644f, 350f, 653f)
                lineTo(223f, 780f)
                close()
                moveTo(780f, 223f)
                lineTo(654f, 349f)
                quadTo(645f, 358f, 633f, 357.5f)
                quadTo(621f, 357f, 612f, 348f)
                quadTo(603f, 339f, 603f, 326.5f)
                quadTo(603f, 314f, 612f, 305f)
                lineTo(737f, 180f)
                lineTo(640f, 180f)
                quadTo(627f, 180f, 618.5f, 171.5f)
                quadTo(610f, 163f, 610f, 150f)
                quadTo(610f, 137f, 618.5f, 128.5f)
                quadTo(627f, 120f, 640f, 120f)
                lineTo(810f, 120f)
                quadTo(823f, 120f, 831.5f, 128.5f)
                quadTo(840f, 137f, 840f, 150f)
                lineTo(840f, 320f)
                quadTo(840f, 333f, 831.5f, 341.5f)
                quadTo(823f, 350f, 810f, 350f)
                quadTo(797f, 350f, 788.5f, 341.5f)
                quadTo(780f, 333f, 780f, 320f)
                lineTo(780f, 223f)
                close()
            }
        }.build()
        return _PanZoom!!
    }

@Suppress("ObjectPropertyName")
private var _PanZoom: ImageVector? = null
