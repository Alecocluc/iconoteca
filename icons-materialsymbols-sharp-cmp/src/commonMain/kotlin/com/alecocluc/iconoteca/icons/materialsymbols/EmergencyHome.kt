package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EmergencyHome: ImageVector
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
                moveTo(480f, 910f)
                lineTo(50f, 480f)
                lineTo(480f, 50f)
                lineTo(910f, 480f)
                lineTo(480f, 910f)
                close()
                moveTo(480f, 824f)
                lineTo(824f, 480f)
                lineTo(480f, 136f)
                lineTo(136f, 480f)
                lineTo(480f, 824f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _EmergencyHome!!
    }

@Suppress("ObjectPropertyName")
private var _EmergencyHome: ImageVector? = null
