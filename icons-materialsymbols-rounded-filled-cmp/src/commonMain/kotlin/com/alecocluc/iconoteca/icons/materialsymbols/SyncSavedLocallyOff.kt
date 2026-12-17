package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SyncSavedLocallyOff: ImageVector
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
                moveTo(740f, 835f)
                lineTo(70f, 835f)
                quadTo(57f, 835f, 48.5f, 826.5f)
                quadTo(40f, 818f, 40f, 805f)
                quadTo(40f, 792f, 48.5f, 783.5f)
                quadTo(57f, 775f, 70f, 775f)
                lineTo(680f, 775f)
                lineTo(634f, 729f)
                lineTo(147f, 729f)
                quadTo(123f, 729f, 105f, 711f)
                quadTo(87f, 693f, 87f, 669f)
                lineTo(87f, 182f)
                lineTo(53f, 148f)
                quadTo(44f, 139f, 44f, 126.5f)
                quadTo(44f, 114f, 53f, 105f)
                quadTo(62f, 96f, 74.5f, 96f)
                quadTo(87f, 96f, 96f, 105f)
                lineTo(859f, 868f)
                quadTo(868f, 877f, 868f, 889f)
                quadTo(868f, 901f, 859f, 910f)
                quadTo(850f, 919f, 837.5f, 919f)
                quadTo(825f, 919f, 816f, 910f)
                lineTo(740f, 835f)
                close()
                moveTo(805f, 729f)
                lineTo(531f, 455f)
                lineTo(628.13f, 357f)
                quadTo(637f, 348f, 637f, 336f)
                quadTo(637f, 324f, 627.83f, 315f)
                quadTo(618.65f, 306f, 606.41f, 306f)
                quadTo(594.17f, 306f, 585f, 315f)
                lineTo(488f, 412f)
                lineTo(202f, 126f)
                lineTo(814f, 126f)
                quadTo(838f, 126f, 856f, 144f)
                quadTo(874f, 162f, 874f, 186f)
                lineTo(874f, 669f)
                quadTo(874f, 695f, 854f, 713f)
                quadTo(834f, 731f, 805f, 729f)
                close()
            }
        }.build()
        return _SyncSavedLocallyOff!!
    }

@Suppress("ObjectPropertyName")
private var _SyncSavedLocallyOff: ImageVector? = null
