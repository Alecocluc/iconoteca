package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SyncSavedLocally: ImageVector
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
                moveTo(437f, 548f)
                lineTo(649f, 336f)
                lineTo(607f, 293f)
                lineTo(437f, 463f)
                lineTo(352f, 378f)
                lineTo(310f, 421f)
                lineTo(437f, 548f)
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
            }
        }.build()
        return _SyncSavedLocally!!
    }

@Suppress("ObjectPropertyName")
private var _SyncSavedLocally: ImageVector? = null
