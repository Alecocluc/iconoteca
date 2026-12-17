package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Verified: ImageVector
    get() {
        if (_Verified != null) {
            return _Verified!!
        }
        _Verified = ImageVector.Builder(
            name = "Verified",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(346f, 900f)
                lineTo(270f, 770f)
                lineTo(119f, 739f)
                lineTo(136f, 592f)
                lineTo(40f, 480f)
                lineTo(136f, 369f)
                lineTo(119f, 222f)
                lineTo(270f, 191f)
                lineTo(346f, 60f)
                lineTo(480f, 122f)
                lineTo(614f, 60f)
                lineTo(691f, 191f)
                lineTo(841f, 222f)
                lineTo(824f, 369f)
                lineTo(920f, 480f)
                lineTo(824f, 592f)
                lineTo(841f, 739f)
                lineTo(691f, 770f)
                lineTo(614f, 900f)
                lineTo(480f, 838f)
                lineTo(346f, 900f)
                close()
                moveTo(373f, 821f)
                lineTo(480f, 776f)
                lineTo(590f, 821f)
                lineTo(657f, 721f)
                lineTo(774f, 691f)
                lineTo(762f, 572f)
                lineTo(843f, 480f)
                lineTo(762f, 386f)
                lineTo(774f, 267f)
                lineTo(657f, 239f)
                lineTo(588f, 139f)
                lineTo(480f, 184f)
                lineTo(370f, 139f)
                lineTo(303f, 239f)
                lineTo(186f, 267f)
                lineTo(198f, 386f)
                lineTo(117f, 480f)
                lineTo(198f, 572f)
                lineTo(186f, 693f)
                lineTo(303f, 721f)
                lineTo(373f, 821f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(437f, 613f)
                lineTo(664f, 388f)
                lineTo(619f, 347f)
                lineTo(437f, 527f)
                lineTo(342f, 428f)
                lineTo(296f, 473f)
                lineTo(437f, 613f)
                close()
            }
        }.build()
        return _Verified!!
    }

@Suppress("ObjectPropertyName")
private var _Verified: ImageVector? = null
