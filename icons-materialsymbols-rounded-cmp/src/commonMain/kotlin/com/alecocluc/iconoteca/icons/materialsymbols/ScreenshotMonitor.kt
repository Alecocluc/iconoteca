package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ScreenshotMonitor: ImageVector
    get() {
        if (_ScreenshotMonitor != null) {
            return _ScreenshotMonitor!!
        }
        _ScreenshotMonitor = ImageVector.Builder(
            name = "ScreenshotMonitor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(720f, 600f)
                lineTo(620f, 600f)
                quadTo(612f, 600f, 606f, 606f)
                quadTo(600f, 612f, 600f, 620f)
                quadTo(600f, 628f, 606f, 634f)
                quadTo(612f, 640f, 620f, 640f)
                lineTo(730f, 640f)
                quadTo(742.75f, 640f, 751.38f, 631.37f)
                quadTo(760f, 622.75f, 760f, 610f)
                lineTo(760f, 500f)
                quadTo(760f, 492f, 754f, 486f)
                quadTo(748f, 480f, 740f, 480f)
                quadTo(732f, 480f, 726f, 486f)
                quadTo(720f, 492f, 720f, 500f)
                lineTo(720f, 600f)
                close()
                moveTo(240f, 280f)
                lineTo(340f, 280f)
                quadTo(348f, 280f, 354f, 274f)
                quadTo(360f, 268f, 360f, 260f)
                quadTo(360f, 252f, 354f, 246f)
                quadTo(348f, 240f, 340f, 240f)
                lineTo(230f, 240f)
                quadTo(217.25f, 240f, 208.63f, 248.62f)
                quadTo(200f, 257.25f, 200f, 270f)
                lineTo(200f, 380f)
                quadTo(200f, 388f, 206f, 394f)
                quadTo(212f, 400f, 220f, 400f)
                quadTo(228f, 400f, 234f, 394f)
                quadTo(240f, 388f, 240f, 380f)
                lineTo(240f, 280f)
                close()
                moveTo(140f, 760f)
                quadTo(116f, 760f, 98f, 742f)
                quadTo(80f, 724f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 810f)
                quadTo(630f, 822.75f, 621.38f, 831.37f)
                quadTo(612.75f, 840f, 600f, 840f)
                lineTo(360f, 840f)
                quadTo(347.25f, 840f, 338.63f, 831.37f)
                quadTo(330f, 822.75f, 330f, 810f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                close()
                moveTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
            }
        }.build()
        return _ScreenshotMonitor!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenshotMonitor: ImageVector? = null
