package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Newsmode: ImageVector
    get() {
        if (_Newsmode != null) {
            return _Newsmode!!
        }
        _Newsmode = ImageVector.Builder(
            name = "Newsmode",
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
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 862f, 822f)
                quadTo(844f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 780f)
                close()
                moveTo(249f, 674f)
                lineTo(711f, 674f)
                lineTo(711f, 614f)
                lineTo(249f, 614f)
                lineTo(249f, 674f)
                close()
                moveTo(249f, 508f)
                lineTo(404f, 508f)
                lineTo(404f, 286f)
                lineTo(249f, 286f)
                lineTo(249f, 508f)
                close()
                moveTo(508f, 508f)
                lineTo(711f, 508f)
                lineTo(711f, 448f)
                lineTo(508f, 448f)
                lineTo(508f, 508f)
                close()
                moveTo(508f, 346f)
                lineTo(711f, 346f)
                lineTo(711f, 286f)
                lineTo(508f, 286f)
                lineTo(508f, 346f)
                close()
                moveTo(140f, 780f)
                lineTo(140f, 180f)
                lineTo(140f, 780f)
                close()
            }
        }.build()
        return _Newsmode!!
    }

@Suppress("ObjectPropertyName")
private var _Newsmode: ImageVector? = null
