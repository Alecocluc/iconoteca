package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.EnergyProgramTimeUsed: ImageVector
    get() {
        if (_EnergyProgramTimeUsed != null) {
            return _EnergyProgramTimeUsed!!
        }
        _EnergyProgramTimeUsed = ImageVector.Builder(
            name = "EnergyProgramTimeUsed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(730f, 460f)
                quadTo(699f, 460f, 670.5f, 449.5f)
                quadTo(642f, 439f, 616f, 422f)
                lineTo(573f, 462f)
                lineTo(532f, 421f)
                lineTo(575f, 377.65f)
                quadTo(559f, 354f, 549.5f, 326.67f)
                quadTo(540f, 299.35f, 540f, 270f)
                quadTo(540f, 191.15f, 595.58f, 135.58f)
                quadTo(651.15f, 80f, 730f, 80f)
                lineTo(920f, 80f)
                lineTo(920f, 270f)
                quadTo(920f, 348.85f, 864.42f, 404.42f)
                quadTo(808.85f, 460f, 730f, 460f)
                close()
                moveTo(679f, 359f)
                lineTo(795f, 243f)
                lineTo(752f, 201f)
                lineTo(637f, 316f)
                lineTo(679f, 359f)
                close()
                moveTo(50f, 870f)
                lineTo(50f, 150f)
                lineTo(480f, 150f)
                lineTo(480f, 520f)
                lineTo(770f, 520f)
                lineTo(770f, 870f)
                lineTo(50f, 870f)
                close()
                moveTo(214f, 713f)
                lineTo(274f, 713f)
                lineTo(274f, 438f)
                lineTo(214f, 438f)
                lineTo(214f, 713f)
                close()
                moveTo(380f, 713f)
                lineTo(440f, 713f)
                lineTo(440f, 307f)
                lineTo(380f, 307f)
                lineTo(380f, 713f)
                close()
                moveTo(546f, 713f)
                lineTo(606f, 713f)
                lineTo(606f, 565f)
                lineTo(546f, 565f)
                lineTo(546f, 713f)
                close()
            }
        }.build()
        return _EnergyProgramTimeUsed!!
    }

@Suppress("ObjectPropertyName")
private var _EnergyProgramTimeUsed: ImageVector? = null
