package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DynamicFeed: ImageVector
    get() {
        if (_DynamicFeed != null) {
            return _DynamicFeed!!
        }
        _DynamicFeed = ImageVector.Builder(
            name = "DynamicFeed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 409f)
                lineTo(140f, 409f)
                lineTo(140f, 780f)
                lineTo(592f, 780f)
                lineTo(592f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(261f, 720f)
                quadTo(237f, 720f, 218.5f, 702f)
                quadTo(200f, 684f, 200f, 660f)
                lineTo(200f, 289f)
                lineTo(260f, 289f)
                lineTo(260f, 660f)
                lineTo(713f, 660f)
                lineTo(713f, 720f)
                lineTo(261f, 720f)
                close()
                moveTo(380f, 600f)
                quadTo(356f, 600f, 338f, 582f)
                quadTo(320f, 564f, 320f, 540f)
                lineTo(320f, 180f)
                quadTo(320f, 156f, 338f, 138f)
                quadTo(356f, 120f, 380f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 540f)
                quadTo(880f, 564f, 862f, 582f)
                quadTo(844f, 600f, 820f, 600f)
                lineTo(380f, 600f)
                close()
                moveTo(380f, 540f)
                lineTo(820f, 540f)
                lineTo(820f, 242f)
                lineTo(380f, 242f)
                lineTo(380f, 540f)
                close()
            }
        }.build()
        return _DynamicFeed!!
    }

@Suppress("ObjectPropertyName")
private var _DynamicFeed: ImageVector? = null
