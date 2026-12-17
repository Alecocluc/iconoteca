package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.GalleryThumbnail: ImageVector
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
                moveTo(40f, 760f)
                lineTo(40f, 200f)
                lineTo(600f, 200f)
                lineTo(600f, 760f)
                lineTo(40f, 760f)
                close()
                moveTo(680f, 440f)
                lineTo(680f, 200f)
                lineTo(920f, 200f)
                lineTo(920f, 440f)
                lineTo(680f, 440f)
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
                moveTo(160f, 600f)
                lineTo(480f, 600f)
                lineTo(375f, 460f)
                lineTo(300f, 560f)
                lineTo(245f, 487f)
                lineTo(160f, 600f)
                close()
                moveTo(680f, 760f)
                lineTo(680f, 520f)
                lineTo(920f, 520f)
                lineTo(920f, 760f)
                lineTo(680f, 760f)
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
