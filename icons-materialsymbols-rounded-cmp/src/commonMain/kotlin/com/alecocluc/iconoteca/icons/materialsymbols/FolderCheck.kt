package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FolderCheck: ImageVector
    get() {
        if (_FolderCheck != null) {
            return _FolderCheck!!
        }
        _FolderCheck = ImageVector.Builder(
            name = "FolderCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(434f, 564f)
                lineTo(370f, 500f)
                quadTo(361f, 491f, 349f, 491f)
                quadTo(337f, 491f, 328f, 500.05f)
                quadTo(319f, 509.11f, 319f, 521.55f)
                quadTo(319f, 534f, 328f, 543f)
                lineTo(412f, 627f)
                quadTo(421.07f, 636f, 433.53f, 636f)
                quadTo(446f, 636f, 455f, 627f)
                lineTo(625f, 457f)
                quadTo(634f, 448.2f, 634f, 436.1f)
                quadTo(634f, 424f, 624.95f, 415f)
                quadTo(615.89f, 406f, 603.45f, 406f)
                quadTo(591f, 406f, 582f, 415f)
                lineTo(434f, 564f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(396f, 160f)
                quadTo(408.44f, 160f, 419.72f, 165f)
                quadTo(431f, 170f, 439.09f, 178.09f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(843f, 220f, 861.5f, 238.5f)
                quadTo(880f, 257f, 880f, 280f)
                lineTo(880f, 740f)
                quadTo(880f, 763f, 861.5f, 781.5f)
                quadTo(843f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _FolderCheck!!
    }

@Suppress("ObjectPropertyName")
private var _FolderCheck: ImageVector? = null
