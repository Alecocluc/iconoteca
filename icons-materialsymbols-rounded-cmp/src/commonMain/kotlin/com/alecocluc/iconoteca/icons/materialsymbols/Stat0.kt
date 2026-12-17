package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Stat0: ImageVector
    get() {
        if (_Stat0 != null) {
            return _Stat0!!
        }
        _Stat0 = ImageVector.Builder(
            name = "Stat0",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(438f, 718f)
                lineTo(242f, 522f)
                quadTo(233f, 513f, 229f, 502f)
                quadTo(225f, 491f, 225f, 480f)
                quadTo(225f, 469f, 229f, 458f)
                quadTo(233f, 447f, 242f, 438f)
                lineTo(438f, 242f)
                quadTo(447f, 233f, 458f, 229f)
                quadTo(469f, 225f, 480f, 225f)
                quadTo(491f, 225f, 502f, 229f)
                quadTo(513f, 233f, 522f, 242f)
                lineTo(718f, 438f)
                quadTo(727f, 447f, 731f, 458f)
                quadTo(735f, 469f, 735f, 480f)
                quadTo(735f, 491f, 731f, 502f)
                quadTo(727f, 513f, 718f, 522f)
                lineTo(522f, 718f)
                quadTo(513f, 727f, 502f, 731f)
                quadTo(491f, 735f, 480f, 735f)
                quadTo(469f, 735f, 458f, 731f)
                quadTo(447f, 727f, 438f, 718f)
                close()
                moveTo(480f, 679f)
                lineTo(679f, 480f)
                lineTo(480f, 281f)
                lineTo(281f, 480f)
                lineTo(480f, 679f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Stat0!!
    }

@Suppress("ObjectPropertyName")
private var _Stat0: ImageVector? = null
