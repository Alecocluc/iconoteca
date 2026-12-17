package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PhotoAlbum: ImageVector
    get() {
        if (_PhotoAlbum != null) {
            return _PhotoAlbum!!
        }
        _PhotoAlbum = ImageVector.Builder(
            name = "PhotoAlbum",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(680f, 140f)
                lineTo(680f, 381f)
                quadTo(680f, 389f, 672.5f, 393.5f)
                quadTo(665f, 398f, 657f, 394f)
                lineTo(597f, 359f)
                quadTo(589.9f, 355f, 582.45f, 355f)
                quadTo(575f, 355f, 568f, 359f)
                lineTo(508f, 394f)
                quadTo(500f, 398f, 493f, 393.5f)
                quadTo(486f, 389f, 486f, 381f)
                lineTo(486f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(448f, 688f)
                lineTo(389f, 616f)
                quadTo(384f, 610f, 377.5f, 610f)
                quadTo(371f, 610f, 366f, 616f)
                lineTo(302f, 699f)
                quadTo(296f, 707f, 300f, 715f)
                quadTo(304f, 723f, 314f, 723f)
                lineTo(651f, 723f)
                quadTo(659.5f, 723f, 663.75f, 715f)
                quadTo(668f, 707f, 663f, 700f)
                lineTo(564f, 568f)
                quadTo(559f, 562f, 552f, 562f)
                quadTo(545f, 562f, 540f, 568f)
                lineTo(448f, 688f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(486f, 381f)
                quadTo(486f, 389f, 493f, 393.5f)
                quadTo(500f, 398f, 508f, 394f)
                lineTo(568f, 359f)
                quadTo(575.1f, 355f, 582.55f, 355f)
                quadTo(590f, 355f, 598f, 359f)
                lineTo(657f, 394f)
                quadTo(665f, 398f, 672.5f, 393.5f)
                quadTo(680f, 389f, 680f, 381f)
                quadTo(680f, 390.39f, 672.5f, 394.7f)
                quadTo(665f, 399f, 657f, 394f)
                lineTo(597f, 360f)
                quadTo(589.9f, 355f, 582.45f, 355f)
                quadTo(575f, 355f, 568f, 360f)
                lineTo(508f, 394f)
                quadTo(500f, 399f, 493f, 394.7f)
                quadTo(486f, 390.39f, 486f, 381f)
                close()
            }
        }.build()
        return _PhotoAlbum!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoAlbum: ImageVector? = null
