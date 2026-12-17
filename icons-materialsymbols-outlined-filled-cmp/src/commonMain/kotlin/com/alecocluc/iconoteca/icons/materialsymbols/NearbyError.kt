package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NearbyError: ImageVector
    get() {
        if (_NearbyError != null) {
            return _NearbyError!!
        }
        _NearbyError = ImageVector.Builder(
            name = "NearbyError",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(815f, 747f)
                lineTo(815f, 404f)
                lineTo(875f, 404f)
                lineTo(875f, 747f)
                lineTo(815f, 747f)
                close()
                moveTo(845f, 887f)
                quadTo(831f, 887f, 820.5f, 876.5f)
                quadTo(810f, 866f, 810f, 852f)
                quadTo(810f, 838f, 820.5f, 827.5f)
                quadTo(831f, 817f, 845f, 817f)
                quadTo(859f, 817f, 869.5f, 827.5f)
                quadTo(880f, 838f, 880f, 852f)
                quadTo(880f, 866f, 869.5f, 876.5f)
                quadTo(859f, 887f, 845f, 887f)
                close()
                moveTo(479.81f, 877f)
                quadTo(468.63f, 877f, 457.81f, 872f)
                quadTo(447f, 867f, 438f, 859f)
                lineTo(101f, 522f)
                quadTo(93f, 513f, 88.5f, 501.69f)
                quadTo(84f, 490.39f, 84f, 478.69f)
                quadTo(84f, 467f, 88.5f, 456f)
                quadTo(93f, 445f, 101f, 437f)
                lineTo(439f, 99f)
                quadTo(448f, 90.5f, 458.88f, 86.25f)
                quadTo(469.75f, 82f, 481f, 82f)
                quadTo(492.25f, 82f, 503.13f, 86f)
                quadTo(514f, 90f, 522f, 99f)
                lineTo(755f, 332f)
                lineTo(755f, 442f)
                lineTo(480f, 167f)
                lineTo(167f, 480f)
                lineTo(480f, 793f)
                lineTo(755f, 518f)
                lineTo(755f, 627f)
                lineTo(523f, 859f)
                quadTo(513.63f, 868f, 502.32f, 872.5f)
                quadTo(491f, 877f, 479.81f, 877f)
                close()
                moveTo(480f, 703f)
                lineTo(257f, 480f)
                lineTo(480f, 257f)
                lineTo(703f, 480f)
                lineTo(480f, 703f)
                close()
            }
        }.build()
        return _NearbyError!!
    }

@Suppress("ObjectPropertyName")
private var _NearbyError: ImageVector? = null
