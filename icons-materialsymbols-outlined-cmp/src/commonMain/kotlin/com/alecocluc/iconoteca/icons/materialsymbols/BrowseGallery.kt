package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BrowseGallery: ImageVector
    get() {
        if (_BrowseGallery != null) {
            return _BrowseGallery!!
        }
        _BrowseGallery = ImageVector.Builder(
            name = "BrowseGallery",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(472f, 634f)
                lineTo(514f, 592f)
                lineTo(390f, 468.1f)
                lineTo(390f, 290f)
                lineTo(330f, 290f)
                lineTo(330f, 492f)
                lineTo(472f, 634f)
                close()
                moveTo(727f, 816f)
                lineTo(727f, 748f)
                quadTo(806f, 711f, 853f, 639f)
                quadTo(900f, 567f, 900f, 479.5f)
                quadTo(900f, 392f, 853f, 319.5f)
                quadTo(806f, 247f, 727f, 211f)
                lineTo(727f, 143f)
                quadTo(831f, 185f, 895.5f, 276.03f)
                quadTo(960f, 367.07f, 960f, 479.03f)
                quadTo(960f, 591f, 896f, 682.5f)
                quadTo(832f, 774f, 727f, 816f)
                close()
                moveTo(219.5f, 810.5f)
                quadTo(154f, 782f, 105.5f, 733.5f)
                quadTo(57f, 685f, 28.5f, 619.5f)
                quadTo(0f, 554f, 0f, 479f)
                quadTo(0f, 404f, 28.5f, 338.5f)
                quadTo(57f, 273f, 105.5f, 224.5f)
                quadTo(154f, 176f, 219.5f, 147.5f)
                quadTo(285f, 119f, 360f, 119f)
                quadTo(435f, 119f, 500.5f, 147.5f)
                quadTo(566f, 176f, 614.5f, 224.5f)
                quadTo(663f, 273f, 691.5f, 338.5f)
                quadTo(720f, 404f, 720f, 479f)
                quadTo(720f, 554f, 691.5f, 619.5f)
                quadTo(663f, 685f, 614.5f, 733.5f)
                quadTo(566f, 782f, 500.5f, 810.5f)
                quadTo(435f, 839f, 360f, 839f)
                quadTo(285f, 839f, 219.5f, 810.5f)
                close()
                moveTo(360f, 779f)
                quadTo(484f, 779f, 572f, 691.68f)
                quadTo(660f, 604.36f, 660f, 479f)
                quadTo(660f, 355f, 572f, 267f)
                quadTo(484f, 179f, 360f, 179f)
                quadTo(234.64f, 179f, 147.32f, 267f)
                quadTo(60f, 355f, 60f, 479f)
                quadTo(60f, 604.36f, 147.32f, 691.68f)
                quadTo(234.64f, 779f, 360f, 779f)
                close()
                moveTo(360f, 479f)
                close()
            }
        }.build()
        return _BrowseGallery!!
    }

@Suppress("ObjectPropertyName")
private var _BrowseGallery: ImageVector? = null
