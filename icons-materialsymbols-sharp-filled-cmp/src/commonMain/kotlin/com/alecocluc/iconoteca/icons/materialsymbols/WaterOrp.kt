package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.WaterOrp: ImageVector
    get() {
        if (_WaterOrp != null) {
            return _WaterOrp!!
        }
        _WaterOrp = ImageVector.Builder(
            name = "WaterOrp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(266f, 874f)
                lineTo(266f, 646f)
                lineTo(434f, 646f)
                lineTo(434f, 874f)
                lineTo(266f, 874f)
                close()
                moveTo(314f, 826f)
                lineTo(386f, 826f)
                lineTo(386f, 694f)
                lineTo(314f, 694f)
                lineTo(314f, 826f)
                close()
                moveTo(480f, 880f)
                lineTo(480f, 640f)
                lineTo(674f, 640f)
                lineTo(674f, 793f)
                lineTo(636f, 793f)
                lineTo(671f, 880f)
                lineTo(619f, 880f)
                lineTo(585f, 794f)
                lineTo(528f, 794f)
                lineTo(528f, 880f)
                lineTo(480f, 880f)
                close()
                moveTo(726f, 880f)
                lineTo(726f, 640f)
                lineTo(920f, 640f)
                lineTo(920f, 794f)
                lineTo(774f, 794f)
                lineTo(774f, 880f)
                lineTo(726f, 880f)
                close()
                moveTo(528f, 746f)
                lineTo(626f, 746f)
                lineTo(626f, 688f)
                lineTo(528f, 688f)
                lineTo(528f, 746f)
                close()
                moveTo(774f, 746f)
                lineTo(872f, 746f)
                lineTo(872f, 688f)
                lineTo(774f, 688f)
                lineTo(774f, 746f)
                close()
                moveTo(206f, 816f)
                quadTo(148f, 771f, 114f, 703f)
                quadTo(80f, 635f, 80f, 552f)
                quadTo(80f, 452f, 159.5f, 334.5f)
                quadTo(239f, 217f, 400f, 80f)
                quadTo(561f, 217f, 640.5f, 334.5f)
                quadTo(720f, 452f, 720f, 552f)
                lineTo(720f, 566f)
                quadTo(720f, 573f, 719f, 580f)
                lineTo(206f, 580f)
                lineTo(206f, 816f)
                close()
            }
        }.build()
        return _WaterOrp!!
    }

@Suppress("ObjectPropertyName")
private var _WaterOrp: ImageVector? = null
