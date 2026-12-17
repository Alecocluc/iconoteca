package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MarkunreadMailbox: ImageVector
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
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 395f)
                quadTo(80f, 371f, 98f, 353f)
                quadTo(116f, 335f, 140f, 335f)
                lineTo(240f, 335f)
                lineTo(240f, 110f)
                quadTo(240f, 97f, 248.5f, 88.5f)
                quadTo(257f, 80f, 270f, 80f)
                lineTo(510f, 80f)
                quadTo(523f, 80f, 531.5f, 88.5f)
                quadTo(540f, 97f, 540f, 110f)
                lineTo(540f, 210f)
                quadTo(540f, 223f, 531.5f, 231.5f)
                quadTo(523f, 240f, 510f, 240f)
                lineTo(300f, 240f)
                lineTo(300f, 513f)
                quadTo(300f, 526f, 308.5f, 534.5f)
                quadTo(317f, 543f, 330f, 543f)
                quadTo(343f, 543f, 351.5f, 534.5f)
                quadTo(360f, 526f, 360f, 513f)
                lineTo(360f, 335f)
                lineTo(820f, 335f)
                quadTo(844f, 335f, 862f, 353f)
                quadTo(880f, 371f, 880f, 395f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(140f, 880f)
                close()
            }
        }.build()
        return _MarkunreadMailbox!!
    }

@Suppress("ObjectPropertyName")
private var _MarkunreadMailbox: ImageVector? = null
