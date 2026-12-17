package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HumidityMid: ImageVector
    get() {
        if (_HumidityMid != null) {
            return _HumidityMid!!
        }
        _HumidityMid = ImageVector.Builder(
            name = "HumidityMid",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 860f)
                quadTo(347f, 860f, 253.5f, 768.29f)
                quadTo(160f, 676.58f, 160f, 545f)
                quadTo(160f, 481.86f, 184.5f, 424.23f)
                quadTo(209f, 366.6f, 254f, 322.5f)
                lineTo(480f, 100f)
                lineTo(706f, 322.5f)
                quadTo(751f, 366.6f, 775.5f, 424.23f)
                quadTo(800f, 481.86f, 800f, 545f)
                quadTo(800f, 676.58f, 706.5f, 768.29f)
                quadTo(613f, 860f, 480f, 860f)
                close()
                moveTo(220f, 545f)
                lineTo(740f, 545f)
                quadTo(740f, 494f, 720.5f, 448f)
                quadTo(701f, 402f, 666f, 367f)
                lineTo(480f, 184f)
                lineTo(294f, 367f)
                quadTo(259f, 402f, 239.5f, 448.04f)
                quadTo(220f, 494.08f, 220f, 545f)
                close()
            }
        }.build()
        return _HumidityMid!!
    }

@Suppress("ObjectPropertyName")
private var _HumidityMid: ImageVector? = null
