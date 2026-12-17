package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyboardArrowLeft: ImageVector
    get() {
        if (_KeyboardArrowLeft != null) {
            return _KeyboardArrowLeft!!
        }
        _KeyboardArrowLeft = ImageVector.Builder(
            name = "KeyboardArrowLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(406f, 479f)
                lineTo(583f, 656f)
                quadTo(592f, 665f, 591.5f, 677f)
                quadTo(591f, 689f, 582f, 698f)
                quadTo(573f, 707f, 560.5f, 707f)
                quadTo(548f, 707f, 539f, 698f)
                lineTo(341f, 500f)
                quadTo(336f, 495f, 334f, 490f)
                quadTo(332f, 485f, 332f, 479f)
                quadTo(332f, 473f, 334f, 468f)
                quadTo(336f, 463f, 341f, 458f)
                lineTo(540f, 259f)
                quadTo(549f, 250f, 561.5f, 250f)
                quadTo(574f, 250f, 583f, 259f)
                quadTo(592f, 268f, 592f, 280.5f)
                quadTo(592f, 293f, 583f, 302f)
                lineTo(406f, 479f)
                close()
            }
        }.build()
        return _KeyboardArrowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardArrowLeft: ImageVector? = null
