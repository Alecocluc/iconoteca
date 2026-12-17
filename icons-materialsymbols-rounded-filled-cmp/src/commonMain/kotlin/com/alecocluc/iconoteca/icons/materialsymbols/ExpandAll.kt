package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ExpandAll: ImageVector
    get() {
        if (_ExpandAll != null) {
            return _ExpandAll!!
        }
        _ExpandAll = ImageVector.Builder(
            name = "ExpandAll",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 792f)
                lineTo(654f, 618f)
                quadTo(663f, 609f, 676f, 609f)
                quadTo(689f, 609f, 698f, 618f)
                quadTo(707f, 627f, 707f, 640f)
                quadTo(707f, 653f, 698f, 662f)
                lineTo(522f, 838f)
                quadTo(505f, 855f, 480f, 855f)
                quadTo(455f, 855f, 438f, 838f)
                lineTo(262f, 662f)
                quadTo(253f, 653f, 253f, 640f)
                quadTo(253f, 627f, 262f, 618f)
                quadTo(271f, 609f, 284f, 609f)
                quadTo(297f, 609f, 306f, 618f)
                lineTo(480f, 792f)
                close()
                moveTo(480f, 168f)
                lineTo(306f, 342f)
                quadTo(297f, 351f, 284f, 351f)
                quadTo(271f, 351f, 262f, 342f)
                quadTo(253f, 333f, 253f, 320f)
                quadTo(253f, 307f, 262f, 298f)
                lineTo(438f, 122f)
                quadTo(455f, 105f, 480f, 105f)
                quadTo(505f, 105f, 522f, 122f)
                lineTo(698f, 298f)
                quadTo(707f, 307f, 707f, 320f)
                quadTo(707f, 333f, 698f, 342f)
                quadTo(689f, 351f, 676f, 351f)
                quadTo(663f, 351f, 654f, 342f)
                lineTo(480f, 168f)
                close()
            }
        }.build()
        return _ExpandAll!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandAll: ImageVector? = null
