package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BookmarkStar: ImageVector
    get() {
        if (_BookmarkStar != null) {
            return _BookmarkStar!!
        }
        _BookmarkStar = ImageVector.Builder(
            name = "BookmarkStar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(389f, 560f)
                lineTo(480f, 505f)
                lineTo(571f, 560f)
                lineTo(547f, 456f)
                lineTo(627f, 387f)
                lineTo(522f, 378f)
                lineTo(480f, 280f)
                lineTo(438f, 378f)
                lineTo(333f, 387f)
                lineTo(413f, 456f)
                lineTo(389f, 560f)
                close()
                moveTo(200f, 840f)
                lineTo(200f, 175f)
                quadTo(200f, 151f, 218f, 133f)
                quadTo(236f, 115f, 260f, 115f)
                lineTo(700f, 115f)
                quadTo(724f, 115f, 742f, 133f)
                quadTo(760f, 151f, 760f, 175f)
                lineTo(760f, 840f)
                lineTo(480f, 720f)
                lineTo(200f, 840f)
                close()
                moveTo(260f, 749f)
                lineTo(480f, 656f)
                lineTo(700f, 749f)
                lineTo(700f, 175f)
                lineTo(260f, 175f)
                lineTo(260f, 749f)
                close()
                moveTo(260f, 175f)
                lineTo(700f, 175f)
                lineTo(260f, 175f)
                close()
            }
        }.build()
        return _BookmarkStar!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkStar: ImageVector? = null
