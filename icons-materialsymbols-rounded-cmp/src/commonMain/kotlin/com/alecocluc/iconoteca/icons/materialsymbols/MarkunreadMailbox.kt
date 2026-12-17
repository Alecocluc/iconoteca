package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MarkunreadMailbox: ImageVector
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
                moveTo(240f, 395f)
                lineTo(140f, 395f)
                lineTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 395f)
                lineTo(390f, 395f)
                quadTo(377.25f, 395f, 368.63f, 386.32f)
                quadTo(360f, 377.65f, 360f, 364.82f)
                quadTo(360f, 352f, 368.63f, 343.5f)
                quadTo(377.25f, 335f, 390f, 335f)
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
                lineTo(240f, 110f)
                quadTo(240f, 97.25f, 248.63f, 88.62f)
                quadTo(257.25f, 80f, 270f, 80f)
                lineTo(510f, 80f)
                quadTo(522.75f, 80f, 531.38f, 88.62f)
                quadTo(540f, 97.25f, 540f, 110f)
                lineTo(540f, 210f)
                quadTo(540f, 222.75f, 531.38f, 231.37f)
                quadTo(522.75f, 240f, 510f, 240f)
                lineTo(300f, 240f)
                lineTo(300f, 513f)
                quadTo(300f, 525.75f, 291.32f, 534.37f)
                quadTo(282.65f, 543f, 269.82f, 543f)
                quadTo(257f, 543f, 248.5f, 534.37f)
                quadTo(240f, 525.75f, 240f, 513f)
                lineTo(240f, 395f)
                close()
                moveTo(140f, 395f)
                lineTo(140f, 820f)
                lineTo(140f, 395f)
                lineTo(140f, 543f)
                lineTo(140f, 395f)
                close()
            }
        }.build()
        return _MarkunreadMailbox!!
    }

@Suppress("ObjectPropertyName")
private var _MarkunreadMailbox: ImageVector? = null
