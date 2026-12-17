package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DirectorySync: ImageVector
    get() {
        if (_DirectorySync != null) {
            return _DirectorySync!!
        }
        _DirectorySync = ImageVector.Builder(
            name = "DirectorySync",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238f, 749f)
                quadTo(181f, 696f, 150.5f, 626.5f)
                quadTo(120f, 557f, 120f, 480f)
                quadTo(120f, 330f, 225f, 225f)
                quadTo(330f, 120f, 480f, 120f)
                lineTo(480f, 40f)
                lineTo(663f, 180f)
                lineTo(480f, 320f)
                lineTo(480f, 240f)
                quadTo(380f, 240f, 310f, 310f)
                quadTo(240f, 380f, 240f, 480f)
                quadTo(240f, 537f, 265f, 587.5f)
                quadTo(290f, 638f, 332f, 676f)
                lineTo(238f, 749f)
                close()
                moveTo(480f, 920f)
                lineTo(297f, 780f)
                lineTo(480f, 640f)
                lineTo(480f, 720f)
                quadTo(580f, 720f, 650f, 650f)
                quadTo(720f, 580f, 720f, 480f)
                quadTo(720f, 423f, 695f, 372f)
                quadTo(670f, 321f, 625f, 284f)
                lineTo(720f, 213f)
                quadTo(778f, 264f, 809f, 333.5f)
                quadTo(840f, 403f, 840f, 480f)
                quadTo(840f, 630f, 735f, 735f)
                quadTo(630f, 840f, 480f, 840f)
                lineTo(480f, 920f)
                close()
            }
        }.build()
        return _DirectorySync!!
    }

@Suppress("ObjectPropertyName")
private var _DirectorySync: ImageVector? = null
