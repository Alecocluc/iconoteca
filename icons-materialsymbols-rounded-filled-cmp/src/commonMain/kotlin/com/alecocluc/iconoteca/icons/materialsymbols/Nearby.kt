package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Nearby: ImageVector
    get() {
        if (_Nearby != null) {
            return _Nearby!!
        }
        _Nearby = ImageVector.Builder(
            name = "Nearby",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(459f, 662f)
                lineTo(298f, 501f)
                quadTo(289f, 492f, 289f, 480f)
                quadTo(289f, 468f, 298f, 459f)
                lineTo(459f, 298f)
                quadTo(468f, 289f, 480f, 289f)
                quadTo(492f, 289f, 501f, 298f)
                lineTo(662f, 459f)
                quadTo(671f, 468f, 671f, 480f)
                quadTo(671f, 492f, 662f, 501f)
                lineTo(501f, 662f)
                quadTo(492f, 671f, 480f, 671f)
                quadTo(468f, 671f, 459f, 662f)
                close()
                moveTo(523f, 859f)
                quadTo(514f, 868f, 503f, 872.5f)
                quadTo(492f, 877f, 481f, 877f)
                quadTo(470f, 877f, 458.5f, 872.5f)
                quadTo(447f, 868f, 438f, 859f)
                lineTo(101f, 522f)
                quadTo(92f, 513f, 87.5f, 502f)
                quadTo(83f, 491f, 83f, 480f)
                quadTo(83f, 469f, 87.5f, 457.5f)
                quadTo(92f, 446f, 101f, 437f)
                lineTo(439f, 99f)
                quadTo(447f, 91f, 458f, 86.5f)
                quadTo(469f, 82f, 480f, 82f)
                quadTo(491f, 82f, 502f, 86.5f)
                quadTo(513f, 91f, 521f, 99f)
                lineTo(859f, 437f)
                quadTo(868f, 446f, 872.5f, 457.5f)
                quadTo(877f, 469f, 877f, 480f)
                quadTo(877f, 491f, 872.5f, 502.5f)
                quadTo(868f, 514f, 859f, 522f)
                lineTo(523f, 859f)
                close()
                moveTo(480f, 793f)
                lineTo(793f, 480f)
                lineTo(480f, 167f)
                lineTo(167f, 480f)
                lineTo(480f, 793f)
                close()
            }
        }.build()
        return _Nearby!!
    }

@Suppress("ObjectPropertyName")
private var _Nearby: ImageVector? = null
