package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SyncSavedLocally: ImageVector
    get() {
        if (_SyncSavedLocally != null) {
            return _SyncSavedLocally!!
        }
        _SyncSavedLocally = ImageVector.Builder(
            name = "SyncSavedLocally",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(438f, 547f)
                lineTo(650f, 335f)
                lineTo(607f, 293f)
                lineTo(437.67f, 463f)
                lineTo(353f, 378f)
                lineTo(310f, 420f)
                lineTo(438f, 547f)
                close()
                moveTo(40f, 840f)
                lineTo(40f, 780f)
                lineTo(920f, 780f)
                lineTo(920f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(80f, 720f)
                lineTo(80f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 720f)
                lineTo(80f, 720f)
                close()
                moveTo(140f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _SyncSavedLocally!!
    }

@Suppress("ObjectPropertyName")
private var _SyncSavedLocally: ImageVector? = null
