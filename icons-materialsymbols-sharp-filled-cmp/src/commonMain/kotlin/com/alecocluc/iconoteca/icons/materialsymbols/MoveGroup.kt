package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.MoveGroup: ImageVector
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
                moveTo(200f, 760f)
                lineTo(200f, 540f)
                lineTo(260f, 540f)
                lineTo(260f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 200f)
                lineTo(260f, 200f)
                lineTo(260f, 360f)
                lineTo(200f, 360f)
                lineTo(200f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 200f)
                lineTo(140f, 200f)
                lineTo(140f, 820f)
                lineTo(760f, 820f)
                lineTo(760f, 880f)
                lineTo(80f, 880f)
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
