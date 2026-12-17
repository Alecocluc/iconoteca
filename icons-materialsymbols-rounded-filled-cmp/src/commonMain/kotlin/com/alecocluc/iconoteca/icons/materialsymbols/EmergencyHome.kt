package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.EmergencyHome: ImageVector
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
                moveTo(458f, 884.5f)
                quadTo(447f, 880f, 438f, 872f)
                lineTo(88f, 522f)
                quadTo(80f, 513f, 75.5f, 502f)
                quadTo(71f, 491f, 71f, 480f)
                quadTo(71f, 469f, 75.5f, 457.5f)
                quadTo(80f, 446f, 88f, 438f)
                lineTo(438f, 88f)
                quadTo(447f, 79f, 458f, 75f)
                quadTo(469f, 71f, 480f, 71f)
                quadTo(491f, 71f, 502.5f, 75f)
                quadTo(514f, 79f, 522f, 88f)
                lineTo(872f, 438f)
                quadTo(881f, 446f, 885f, 457.5f)
                quadTo(889f, 469f, 889f, 480f)
                quadTo(889f, 491f, 885f, 502f)
                quadTo(881f, 513f, 872f, 522f)
                lineTo(522f, 872f)
                quadTo(514f, 880f, 502.5f, 884.5f)
                quadTo(491f, 889f, 480f, 889f)
                quadTo(469f, 889f, 458f, 884.5f)
                close()
                moveTo(501.5f, 511.5f)
                quadTo(510f, 503f, 510f, 490f)
                lineTo(510f, 310f)
                quadTo(510f, 297f, 501.5f, 288.5f)
                quadTo(493f, 280f, 480f, 280f)
                quadTo(467f, 280f, 458.5f, 288.5f)
                quadTo(450f, 297f, 450f, 310f)
                lineTo(450f, 490f)
                quadTo(450f, 503f, 458.5f, 511.5f)
                quadTo(467f, 520f, 480f, 520f)
                quadTo(493f, 520f, 501.5f, 511.5f)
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
            }
        }.build()
        return _EmergencyHome!!
    }

@Suppress("ObjectPropertyName")
private var _EmergencyHome: ImageVector? = null
