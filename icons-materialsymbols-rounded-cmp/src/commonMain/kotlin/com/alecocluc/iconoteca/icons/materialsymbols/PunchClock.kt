package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PunchClock: ImageVector
    get() {
        if (_PunchClock != null) {
            return _PunchClock!!
        }
        _PunchClock = ImageVector.Builder(
            name = "PunchClock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 880f)
                quadTo(157f, 880f, 138.5f, 861.5f)
                quadTo(120f, 843f, 120f, 820f)
                lineTo(120f, 300f)
                quadTo(120f, 277f, 138.5f, 258.5f)
                quadTo(157f, 240f, 180f, 240f)
                lineTo(250f, 240f)
                lineTo(250f, 100f)
                quadTo(250f, 75.25f, 267.63f, 57.62f)
                quadTo(285.25f, 40f, 310f, 40f)
                lineTo(650f, 40f)
                quadTo(674.75f, 40f, 692.38f, 57.62f)
                quadTo(710f, 75.25f, 710f, 100f)
                lineTo(710f, 240f)
                lineTo(780f, 240f)
                quadTo(803f, 240f, 821.5f, 258.5f)
                quadTo(840f, 277f, 840f, 300f)
                lineTo(840f, 820f)
                quadTo(840f, 843f, 821.5f, 861.5f)
                quadTo(803f, 880f, 780f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(310f, 240f)
                lineTo(650f, 240f)
                lineTo(650f, 100f)
                lineTo(310f, 100f)
                lineTo(310f, 240f)
                close()
                moveTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 300f)
                lineTo(180f, 300f)
                lineTo(180f, 820f)
                close()
                moveTo(480.05f, 755f)
                quadTo(561f, 755f, 618f, 697.95f)
                quadTo(675f, 640.89f, 675f, 559.95f)
                quadTo(675f, 479f, 617.95f, 422f)
                quadTo(560.89f, 365f, 479.95f, 365f)
                quadTo(399f, 365f, 342f, 422.05f)
                quadTo(285f, 479.11f, 285f, 560.05f)
                quadTo(285f, 641f, 342.05f, 698f)
                quadTo(399.11f, 755f, 480.05f, 755f)
                close()
                moveTo(480.05f, 705f)
                quadTo(420f, 705f, 377.5f, 662.55f)
                quadTo(335f, 620.1f, 335f, 560.05f)
                quadTo(335f, 500f, 377.45f, 457.5f)
                quadTo(419.9f, 415f, 479.95f, 415f)
                quadTo(540f, 415f, 582.5f, 457.45f)
                quadTo(625f, 499.9f, 625f, 559.95f)
                quadTo(625f, 620f, 582.55f, 662.5f)
                quadTo(540.1f, 705f, 480.05f, 705f)
                close()
                moveTo(500f, 552f)
                lineTo(500f, 480f)
                quadTo(500f, 472f, 494f, 466f)
                quadTo(488f, 460f, 480f, 460f)
                quadTo(472f, 460f, 466f, 466f)
                quadTo(460f, 472f, 460f, 480f)
                lineTo(460f, 556f)
                quadTo(460f, 561.57f, 462f, 566.78f)
                quadTo(464f, 572f, 469f, 577f)
                lineTo(512f, 620f)
                quadTo(518f, 626f, 526f, 626f)
                quadTo(534f, 626f, 540f, 620f)
                quadTo(546f, 614f, 546f, 606f)
                quadTo(546f, 598f, 540f, 592f)
                lineTo(500f, 552f)
                close()
                moveTo(480f, 560f)
                close()
            }
        }.build()
        return _PunchClock!!
    }

@Suppress("ObjectPropertyName")
private var _PunchClock: ImageVector? = null
