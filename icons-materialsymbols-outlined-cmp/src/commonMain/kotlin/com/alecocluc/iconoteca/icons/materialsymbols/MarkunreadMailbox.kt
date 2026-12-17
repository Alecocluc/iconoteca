package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MarkunreadMailbox: ImageVector
    get() {
        if (_MarkunreadMailbox != null) {
            return _MarkunreadMailbox!!
        }
        _MarkunreadMailbox = ImageVector.Builder(
            name = "MarkunreadMailbox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 543f)
                lineTo(240f, 395f)
                lineTo(140f, 395f)
                lineTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 395f)
                lineTo(360f, 395f)
                lineTo(360f, 335f)
                lineTo(820f, 335f)
                quadTo(844f, 335f, 862f, 353f)
                quadTo(880f, 371f, 880f, 395f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 395f)
                quadTo(80f, 371f, 98f, 353f)
                quadTo(116f, 335f, 140f, 335f)
                lineTo(240f, 335f)
                lineTo(240f, 80f)
                lineTo(540f, 80f)
                lineTo(540f, 240f)
                lineTo(300f, 240f)
                lineTo(300f, 543f)
                lineTo(240f, 543f)
                close()
                moveTo(140f, 395f)
                lineTo(140f, 543f)
                lineTo(140f, 395f)
                lineTo(140f, 820f)
                lineTo(140f, 395f)
                close()
            }
        }.build()
        return _MarkunreadMailbox!!
    }

@Suppress("ObjectPropertyName")
private var _MarkunreadMailbox: ImageVector? = null
