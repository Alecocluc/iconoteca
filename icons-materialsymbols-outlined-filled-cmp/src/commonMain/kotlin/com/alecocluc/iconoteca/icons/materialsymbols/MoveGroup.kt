package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MoveGroup: ImageVector
    get() {
        if (_MoveGroup != null) {
            return _MoveGroup!!
        }
        _MoveGroup = ImageVector.Builder(
            name = "MoveGroup",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 760f)
                quadTo(236f, 760f, 218f, 742f)
                quadTo(200f, 724f, 200f, 700f)
                lineTo(200f, 540f)
                lineTo(260f, 540f)
                lineTo(260f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 200f)
                lineTo(260f, 200f)
                lineTo(260f, 360f)
                lineTo(200f, 360f)
                lineTo(200f, 140f)
                quadTo(200f, 116f, 218f, 98f)
                quadTo(236f, 80f, 260f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(260f, 760f)
                close()
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(500f, 616f)
                lineTo(458f, 574f)
                lineTo(551f, 480f)
                lineTo(200f, 480f)
                lineTo(200f, 420f)
                lineTo(551f, 420f)
                lineTo(458f, 326f)
                lineTo(500f, 284f)
                lineTo(666f, 450f)
                lineTo(500f, 616f)
                close()
            }
        }.build()
        return _MoveGroup!!
    }

@Suppress("ObjectPropertyName")
private var _MoveGroup: ImageVector? = null
