package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VideoTemplate: ImageVector
    get() {
        if (_VideoTemplate != null) {
            return _VideoTemplate!!
        }
        _VideoTemplate = ImageVector.Builder(
            name = "VideoTemplate",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 920f)
                quadTo(156f, 920f, 138f, 902f)
                quadTo(120f, 884f, 120f, 860f)
                lineTo(120f, 775f)
                lineTo(180f, 775f)
                lineTo(180f, 860f)
                lineTo(780f, 860f)
                lineTo(780f, 775f)
                lineTo(840f, 775f)
                lineTo(840f, 860f)
                quadTo(840f, 884f, 822f, 902f)
                quadTo(804f, 920f, 780f, 920f)
                lineTo(180f, 920f)
                close()
                moveTo(140f, 715f)
                quadTo(116f, 715f, 98f, 697f)
                quadTo(80f, 679f, 80f, 655f)
                lineTo(80f, 305f)
                quadTo(80f, 281f, 98f, 263f)
                quadTo(116f, 245f, 140f, 245f)
                lineTo(820f, 245f)
                quadTo(844f, 245f, 862f, 263f)
                quadTo(880f, 281f, 880f, 305f)
                lineTo(880f, 655f)
                quadTo(880f, 679f, 862f, 697f)
                quadTo(844f, 715f, 820f, 715f)
                lineTo(140f, 715f)
                close()
                moveTo(120f, 185f)
                lineTo(120f, 100f)
                quadTo(120f, 76f, 138f, 58f)
                quadTo(156f, 40f, 180f, 40f)
                lineTo(780f, 40f)
                quadTo(804f, 40f, 822f, 58f)
                quadTo(840f, 76f, 840f, 100f)
                lineTo(840f, 185f)
                lineTo(780f, 185f)
                lineTo(780f, 100f)
                lineTo(180f, 100f)
                lineTo(180f, 185f)
                lineTo(120f, 185f)
                close()
                moveTo(140f, 655f)
                lineTo(820f, 655f)
                lineTo(820f, 305f)
                lineTo(140f, 305f)
                lineTo(140f, 655f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(409f, 583f)
                lineTo(582f, 480f)
                lineTo(409f, 376f)
                lineTo(409f, 583f)
                close()
            }
        }.build()
        return _VideoTemplate!!
    }

@Suppress("ObjectPropertyName")
private var _VideoTemplate: ImageVector? = null
