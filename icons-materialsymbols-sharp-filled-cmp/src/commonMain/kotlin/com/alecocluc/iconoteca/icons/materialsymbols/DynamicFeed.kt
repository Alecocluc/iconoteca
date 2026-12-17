package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.DynamicFeed: ImageVector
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
                moveTo(80f, 840f)
                lineTo(80f, 409f)
                lineTo(140f, 409f)
                lineTo(140f, 780f)
                lineTo(592f, 780f)
                lineTo(592f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(200f, 720f)
                lineTo(200f, 289f)
                lineTo(260f, 289f)
                lineTo(260f, 660f)
                lineTo(713f, 660f)
                lineTo(713f, 720f)
                lineTo(200f, 720f)
                close()
                moveTo(320f, 600f)
                lineTo(320f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 600f)
                lineTo(320f, 600f)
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
