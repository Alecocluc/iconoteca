package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Icecream: ImageVector
    get() {
        if (_Icecream != null) {
            return _Icecream!!
        }
        _Icecream = ImageVector.Builder(
            name = "Icecream",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(479f, 920f)
                lineTo(298f, 552f)
                quadTo(229f, 564f, 174.5f, 522f)
                quadTo(120f, 480f, 120f, 405f)
                quadTo(120f, 360f, 147.5f, 317f)
                quadTo(175f, 274f, 228f, 259f)
                quadTo(244f, 160f, 316.5f, 100f)
                quadTo(389f, 40f, 480f, 40f)
                quadTo(571f, 40f, 643f, 100f)
                quadTo(715f, 160f, 732f, 259f)
                quadTo(785f, 274f, 812.5f, 317f)
                quadTo(840f, 360f, 840f, 405f)
                quadTo(840f, 480f, 783.5f, 522f)
                quadTo(727f, 564f, 664f, 552f)
                lineTo(479f, 920f)
                close()
                moveTo(479f, 784f)
                lineTo(607f, 532f)
                lineTo(601f, 526f)
                quadTo(573f, 541f, 540.5f, 548f)
                quadTo(508f, 555f, 483f, 555f)
                quadTo(451f, 555f, 418f, 548f)
                quadTo(385f, 541f, 360f, 526f)
                lineTo(354f, 531f)
                lineTo(479f, 784f)
                close()
            }
        }.build()
        return _Icecream!!
    }

@Suppress("ObjectPropertyName")
private var _Icecream: ImageVector? = null
