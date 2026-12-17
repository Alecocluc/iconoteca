package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FolderShared: ImageVector
    get() {
        if (_FolderShared != null) {
            return _FolderShared!!
        }
        _FolderShared = ImageVector.Builder(
            name = "FolderShared",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(439f, 670f)
                lineTo(759f, 670f)
                lineTo(759f, 651f)
                quadTo(759f, 609f, 716.5f, 582.5f)
                quadTo(674f, 556f, 599f, 556f)
                quadTo(524f, 556f, 481.5f, 582.5f)
                quadTo(439f, 609f, 439f, 651f)
                lineTo(439f, 670f)
                close()
                moveTo(650.5f, 474.58f)
                quadTo(672f, 453.16f, 672f, 423.08f)
                quadTo(672f, 393f, 650.58f, 371.5f)
                quadTo(629.16f, 350f, 599.08f, 350f)
                quadTo(569f, 350f, 547.5f, 371.42f)
                quadTo(526f, 392.84f, 526f, 422.92f)
                quadTo(526f, 453f, 547.42f, 474.5f)
                quadTo(568.84f, 496f, 598.92f, 496f)
                quadTo(629f, 496f, 650.5f, 474.58f)
                close()
            }
        }.build()
        return _FolderShared!!
    }

@Suppress("ObjectPropertyName")
private var _FolderShared: ImageVector? = null
