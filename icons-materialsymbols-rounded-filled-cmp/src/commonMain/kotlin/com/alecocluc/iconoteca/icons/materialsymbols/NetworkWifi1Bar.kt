package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NetworkWifi1Bar: ImageVector
    get() {
        if (_NetworkWifi1Bar != null) {
            return _NetworkWifi1Bar!!
        }
        _NetworkWifi1Bar = ImageVector.Builder(
            name = "NetworkWifi1Bar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(344f, 622f)
                quadTo(372.57f, 598.79f, 407.43f, 585.89f)
                quadTo(442.29f, 573f, 480f, 573f)
                quadTo(517.71f, 573f, 552.57f, 585.89f)
                quadTo(587.43f, 598.79f, 616f, 622f)
                lineTo(872f, 366f)
                quadTo(785f, 298f, 687.5f, 259f)
                quadTo(590f, 220f, 480f, 220f)
                quadTo(370f, 220f, 272.5f, 259f)
                quadTo(175f, 298f, 88f, 366f)
                lineTo(344f, 622f)
                close()
                moveTo(438f, 798f)
                lineTo(47f, 407f)
                quadTo(38f, 397.92f, 33.5f, 386.57f)
                quadTo(29f, 375.22f, 29f, 363.86f)
                quadTo(29f, 351f, 34.5f, 339.1f)
                quadTo(40f, 327.21f, 51f, 318f)
                quadTo(142f, 242f, 251.5f, 201f)
                quadTo(361f, 160f, 480f, 160f)
                quadTo(599f, 160f, 708.5f, 201f)
                quadTo(818f, 242f, 909f, 318f)
                quadTo(920f, 327.12f, 925.5f, 338.9f)
                quadTo(931f, 350.68f, 931f, 363.6f)
                quadTo(931f, 375f, 926.5f, 386.43f)
                quadTo(922f, 397.86f, 913f, 407f)
                lineTo(522f, 798f)
                quadTo(513f, 807f, 502f, 811f)
                quadTo(491f, 815f, 480f, 815f)
                quadTo(469f, 815f, 458f, 811f)
                quadTo(447f, 807f, 438f, 798f)
                close()
            }
        }.build()
        return _NetworkWifi1Bar!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkWifi1Bar: ImageVector? = null
