package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VerifiedOff: ImageVector
    get() {
        if (_VerifiedOff != null) {
            return _VerifiedOff!!
        }
        _VerifiedOff = ImageVector.Builder(
            name = "VerifiedOff",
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
                lineTo(135f, 219f)
                lineTo(70f, 154f)
                lineTo(112f, 112f)
                lineTo(861f, 861f)
                lineTo(818f, 904f)
                lineTo(689f, 774f)
                lineTo(614f, 900f)
                lineTo(480f, 838f)
                lineTo(346f, 900f)
                close()
                moveTo(824f, 592f)
                lineTo(842f, 745f)
                lineTo(572f, 479f)
                lineTo(664f, 388f)
                lineTo(619f, 347f)
                lineTo(529f, 437f)
                lineTo(273f, 185f)
                lineTo(346f, 60f)
                lineTo(480f, 122f)
                lineTo(614f, 60f)
                lineTo(691f, 191f)
                lineTo(841f, 222f)
                lineTo(824f, 369f)
                lineTo(920f, 480f)
                lineTo(824f, 592f)
                close()
                moveTo(437f, 613f)
                lineTo(483f, 568f)
                lineTo(432f, 517f)
                lineTo(343f, 427f)
                lineTo(296f, 473f)
                lineTo(437f, 613f)
                close()
            }
        }.build()
        return _VerifiedOff!!
    }

@Suppress("ObjectPropertyName")
private var _VerifiedOff: ImageVector? = null
