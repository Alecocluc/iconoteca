package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CallMissedOutgoing: ImageVector
    get() {
        if (_CallMissedOutgoing != null) {
            return _CallMissedOutgoing!!
        }
        _CallMissedOutgoing = ImageVector.Builder(
            name = "CallMissedOutgoing",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 389f)
                lineTo(517f, 652f)
                quadTo(508f, 661f, 497f, 665f)
                quadTo(486f, 669f, 475f, 669f)
                quadTo(464f, 669f, 453f, 665f)
                quadTo(442f, 661f, 433f, 652f)
                lineTo(140f, 359f)
                quadTo(131f, 350f, 131f, 337.84f)
                quadTo(131f, 325.68f, 139.61f, 316.84f)
                quadTo(149f, 308f, 161.47f, 308f)
                quadTo(173.93f, 308f, 183f, 317f)
                lineTo(475f, 609f)
                lineTo(741f, 343f)
                lineTo(559f, 343f)
                quadTo(546.25f, 343f, 537.63f, 334.32f)
                quadTo(529f, 325.65f, 529f, 312.82f)
                quadTo(529f, 300f, 537.63f, 291.5f)
                quadTo(546.25f, 283f, 559f, 283f)
                lineTo(810f, 283f)
                quadTo(822.75f, 283f, 831.38f, 291.62f)
                quadTo(840f, 300.25f, 840f, 313f)
                lineTo(840f, 571f)
                quadTo(840f, 583.75f, 831.32f, 592.37f)
                quadTo(822.65f, 601f, 809.82f, 601f)
                quadTo(797f, 601f, 788.5f, 592.37f)
                quadTo(780f, 583.75f, 780f, 571f)
                lineTo(780f, 389f)
                close()
            }
        }.build()
        return _CallMissedOutgoing!!
    }

@Suppress("ObjectPropertyName")
private var _CallMissedOutgoing: ImageVector? = null
