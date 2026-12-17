package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SyncSavedLocallyOff: ImageVector
    get() {
        if (_SyncSavedLocallyOff != null) {
            return _SyncSavedLocallyOff!!
        }
        _SyncSavedLocallyOff = ImageVector.Builder(
            name = "SyncSavedLocallyOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(837f, 932f)
                lineTo(740f, 835f)
                lineTo(40f, 835f)
                lineTo(40f, 775f)
                lineTo(680f, 775f)
                lineTo(634f, 729f)
                lineTo(87f, 729f)
                lineTo(87f, 182f)
                lineTo(32f, 127f)
                lineTo(75f, 84f)
                lineTo(880f, 889f)
                lineTo(837f, 932f)
                close()
                moveTo(874f, 731f)
                lineTo(805f, 731f)
                lineTo(530f, 455f)
                lineTo(649f, 336f)
                lineTo(607f, 293f)
                lineTo(488f, 412f)
                lineTo(202f, 126f)
                lineTo(874f, 126f)
                lineTo(874f, 731f)
                close()
            }
        }.build()
        return _SyncSavedLocallyOff!!
    }

@Suppress("ObjectPropertyName")
private var _SyncSavedLocallyOff: ImageVector? = null
