package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ScreenshotMonitor: ImageVector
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
                moveTo(600f, 640f)
                lineTo(760f, 640f)
                lineTo(760f, 480f)
                lineTo(720f, 480f)
                lineTo(720f, 600f)
                lineTo(600f, 600f)
                lineTo(600f, 640f)
                close()
                moveTo(200f, 400f)
                lineTo(240f, 400f)
                lineTo(240f, 280f)
                lineTo(360f, 280f)
                lineTo(360f, 240f)
                lineTo(200f, 240f)
                lineTo(200f, 400f)
                close()
                moveTo(330f, 840f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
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
                lineTo(630f, 840f)
                lineTo(330f, 840f)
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
