package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.GalleryThumbnail: ImageVector
    get() {
        if (_GalleryThumbnail != null) {
            return _GalleryThumbnail!!
        }
        _GalleryThumbnail = ImageVector.Builder(
            name = "GalleryThumbnail",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 760f)
                quadTo(75.25f, 760f, 57.63f, 742.37f)
                quadTo(40f, 724.75f, 40f, 700f)
                lineTo(40f, 260f)
                quadTo(40f, 235.25f, 57.63f, 217.62f)
                quadTo(75.25f, 200f, 100f, 200f)
                lineTo(540f, 200f)
                quadTo(564.75f, 200f, 582.38f, 217.62f)
                quadTo(600f, 235.25f, 600f, 260f)
                lineTo(600f, 700f)
                quadTo(600f, 724.75f, 582.38f, 742.37f)
                quadTo(564.75f, 760f, 540f, 760f)
                lineTo(100f, 760f)
                close()
                moveTo(720f, 440f)
                quadTo(703f, 440f, 691.5f, 428.5f)
                quadTo(680f, 417f, 680f, 400f)
                lineTo(680f, 240f)
                quadTo(680f, 223f, 691.5f, 211.5f)
                quadTo(703f, 200f, 720f, 200f)
                lineTo(880f, 200f)
                quadTo(897f, 200f, 908.5f, 211.5f)
                quadTo(920f, 223f, 920f, 240f)
                lineTo(920f, 400f)
                quadTo(920f, 417f, 908.5f, 428.5f)
                quadTo(897f, 440f, 880f, 440f)
                lineTo(720f, 440f)
                close()
                moveTo(740f, 380f)
                lineTo(860f, 380f)
                lineTo(860f, 260f)
                lineTo(740f, 260f)
                lineTo(740f, 380f)
                close()
                moveTo(100f, 700f)
                lineTo(540f, 700f)
                lineTo(540f, 260f)
                lineTo(100f, 260f)
                lineTo(100f, 700f)
                close()
                moveTo(190f, 600f)
                lineTo(450f, 600f)
                quadTo(458.5f, 600f, 462.75f, 592f)
                quadTo(467f, 584f, 462f, 576f)
                lineTo(387f, 476f)
                quadTo(382f, 470f, 375f, 470f)
                quadTo(368f, 470f, 363f, 476f)
                lineTo(300f, 560f)
                lineTo(257f, 503f)
                quadTo(252f, 497f, 245f, 497f)
                quadTo(238f, 497f, 233f, 503f)
                lineTo(178f, 576f)
                quadTo(173f, 584f, 177.25f, 592f)
                quadTo(181.5f, 600f, 190f, 600f)
                close()
                moveTo(720f, 760f)
                quadTo(703f, 760f, 691.5f, 748.5f)
                quadTo(680f, 737f, 680f, 720f)
                lineTo(680f, 560f)
                quadTo(680f, 543f, 691.5f, 531.5f)
                quadTo(703f, 520f, 720f, 520f)
                lineTo(880f, 520f)
                quadTo(897f, 520f, 908.5f, 531.5f)
                quadTo(920f, 543f, 920f, 560f)
                lineTo(920f, 720f)
                quadTo(920f, 737f, 908.5f, 748.5f)
                quadTo(897f, 760f, 880f, 760f)
                lineTo(720f, 760f)
                close()
                moveTo(740f, 700f)
                lineTo(860f, 700f)
                lineTo(860f, 580f)
                lineTo(740f, 580f)
                lineTo(740f, 700f)
                close()
                moveTo(100f, 700f)
                lineTo(100f, 260f)
                lineTo(100f, 700f)
                close()
                moveTo(740f, 380f)
                lineTo(740f, 260f)
                lineTo(740f, 380f)
                close()
                moveTo(740f, 700f)
                lineTo(740f, 580f)
                lineTo(740f, 700f)
                close()
            }
        }.build()
        return _GalleryThumbnail!!
    }

@Suppress("ObjectPropertyName")
private var _GalleryThumbnail: ImageVector? = null
