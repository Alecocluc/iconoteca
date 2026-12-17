package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HumidityHigh: ImageVector
    get() {
        if (_HumidityHigh != null) {
            return _HumidityHigh!!
        }
        _HumidityHigh = ImageVector.Builder(
            name = "HumidityHigh",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 860f)
                quadTo(347f, 860f, 253.5f, 768.5f)
                quadTo(160f, 677f, 160f, 545f)
                quadTo(160f, 482f, 184.5f, 424.5f)
                quadTo(209f, 367f, 254f, 322f)
                lineTo(438f, 141f)
                quadTo(447f, 133f, 458f, 128.5f)
                quadTo(469f, 124f, 480f, 124f)
                quadTo(491f, 124f, 502f, 128.5f)
                quadTo(513f, 133f, 522f, 141f)
                lineTo(706f, 322f)
                quadTo(751f, 367f, 775.5f, 424.5f)
                quadTo(800f, 482f, 800f, 545f)
                quadTo(800f, 677f, 706.5f, 768.5f)
                quadTo(613f, 860f, 480f, 860f)
                close()
            }
        }.build()
        return _HumidityHigh!!
    }

@Suppress("ObjectPropertyName")
private var _HumidityHigh: ImageVector? = null
