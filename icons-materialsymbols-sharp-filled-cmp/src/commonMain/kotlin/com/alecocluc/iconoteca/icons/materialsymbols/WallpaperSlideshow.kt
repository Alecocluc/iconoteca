package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.WallpaperSlideshow: ImageVector
    get() {
        if (_WallpaperSlideshow != null) {
            return _WallpaperSlideshow!!
        }
        _WallpaperSlideshow = ImageVector.Builder(
            name = "WallpaperSlideshow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(658.5f, 301.32f)
                quadTo(650f, 292.65f, 650f, 279.82f)
                quadTo(650f, 267f, 658.68f, 258.5f)
                quadTo(667.35f, 250f, 680.18f, 250f)
                quadTo(693f, 250f, 701.5f, 258.68f)
                quadTo(710f, 267.35f, 710f, 280.18f)
                quadTo(710f, 293f, 701.32f, 301.5f)
                quadTo(692.65f, 310f, 679.82f, 310f)
                quadTo(667f, 310f, 658.5f, 301.32f)
                close()
                moveTo(345f, 583f)
                lineTo(438f, 460f)
                lineTo(506f, 547f)
                lineTo(609f, 412f)
                lineTo(736f, 583f)
                lineTo(345f, 583f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(200f, 405f)
                lineTo(200f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 405f)
                lineTo(200f, 405f)
                close()
                moveTo(200f, 760f)
                lineTo(200f, 465f)
                lineTo(260f, 465f)
                lineTo(260f, 700f)
                lineTo(510f, 700f)
                lineTo(510f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(570f, 760f)
                lineTo(570f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 465f)
                lineTo(880f, 465f)
                lineTo(880f, 760f)
                lineTo(570f, 760f)
                close()
                moveTo(820f, 405f)
                lineTo(820f, 140f)
                lineTo(570f, 140f)
                lineTo(570f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 405f)
                lineTo(820f, 405f)
                close()
            }
        }.build()
        return _WallpaperSlideshow!!
    }

@Suppress("ObjectPropertyName")
private var _WallpaperSlideshow: ImageVector? = null
