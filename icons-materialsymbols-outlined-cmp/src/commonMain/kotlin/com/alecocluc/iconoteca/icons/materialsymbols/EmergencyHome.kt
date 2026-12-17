package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EmergencyHome: ImageVector
    get() {
        if (_EmergencyHome != null) {
            return _EmergencyHome!!
        }
        _EmergencyHome = ImageVector.Builder(
            name = "EmergencyHome",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458.04f, 884.57f)
                quadTo(447.07f, 880.13f, 438f, 872f)
                lineTo(88f, 522f)
                quadTo(79.87f, 512.93f, 75.43f, 501.96f)
                quadTo(71f, 491f, 71f, 480f)
                quadTo(71f, 469f, 75.43f, 457.66f)
                quadTo(79.87f, 446.32f, 88f, 438f)
                lineTo(438f, 88f)
                quadTo(447.07f, 79.13f, 458.04f, 75.07f)
                quadTo(469f, 71f, 480f, 71f)
                quadTo(491f, 71f, 502.34f, 75.07f)
                quadTo(513.68f, 79.13f, 522f, 88f)
                lineTo(872f, 438f)
                quadTo(880.87f, 446.32f, 884.93f, 457.66f)
                quadTo(889f, 469f, 889f, 480f)
                quadTo(889f, 491f, 884.93f, 501.96f)
                quadTo(880.87f, 512.93f, 872f, 522f)
                lineTo(522f, 872f)
                quadTo(513.68f, 880.13f, 502.34f, 884.57f)
                quadTo(491f, 889f, 480f, 889f)
                quadTo(469f, 889f, 458.04f, 884.57f)
                close()
                moveTo(480f, 829f)
                lineTo(829f, 480f)
                lineTo(480f, 131f)
                lineTo(131f, 480f)
                lineTo(480f, 829f)
                close()
                moveTo(450f, 520f)
                lineTo(510f, 520f)
                lineTo(510f, 280f)
                lineTo(450f, 280f)
                lineTo(450f, 520f)
                close()
                moveTo(501f, 621f)
                quadTo(510f, 612f, 510f, 600f)
                quadTo(510f, 588f, 501f, 579f)
                quadTo(492f, 570f, 480f, 570f)
                quadTo(468f, 570f, 459f, 579f)
                quadTo(450f, 588f, 450f, 600f)
                quadTo(450f, 612f, 459f, 621f)
                quadTo(468f, 630f, 480f, 630f)
                quadTo(492f, 630f, 501f, 621f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _EmergencyHome!!
    }

@Suppress("ObjectPropertyName")
private var _EmergencyHome: ImageVector? = null
