package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BrowseActivity: ImageVector
    get() {
        if (_BrowseActivity != null) {
            return _BrowseActivity!!
        }
        _BrowseActivity = ImageVector.Builder(
            name = "BrowseActivity",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 370f)
                lineTo(80f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 370f)
                lineTo(820f, 370f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 370f)
                lineTo(80f, 370f)
                close()
                moveTo(80f, 720f)
                lineTo(80f, 430f)
                lineTo(140f, 430f)
                lineTo(140f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 430f)
                lineTo(880f, 430f)
                lineTo(880f, 720f)
                lineTo(80f, 720f)
                close()
                moveTo(80f, 430f)
                lineTo(80f, 370f)
                lineTo(339f, 370f)
                lineTo(402f, 498f)
                lineTo(542f, 252f)
                lineTo(580f, 252f)
                lineTo(638f, 370f)
                lineTo(880f, 370f)
                lineTo(880f, 430f)
                lineTo(600f, 430f)
                lineTo(558f, 345f)
                lineTo(418f, 590f)
                lineTo(381f, 590f)
                lineTo(301f, 430f)
                lineTo(80f, 430f)
                close()
                moveTo(40f, 840f)
                lineTo(40f, 780f)
                lineTo(920f, 780f)
                lineTo(920f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(480f, 420f)
                close()
            }
        }.build()
        return _BrowseActivity!!
    }

@Suppress("ObjectPropertyName")
private var _BrowseActivity: ImageVector? = null
