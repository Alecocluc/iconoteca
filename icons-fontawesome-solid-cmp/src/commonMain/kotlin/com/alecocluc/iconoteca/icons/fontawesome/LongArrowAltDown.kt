package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LongArrowAltDown: ImageVector
    get() {
        if (_LongArrowAltDown != null) {
            return _LongArrowAltDown!!
        }
        _LongArrowAltDown = ImageVector.Builder(
            name = "LongArrowAltDown",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(137.4f, 534.6f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                lineToRelative(128f, -128f)
                curveToRelative(9.2f, -9.2f, 11.9f, -22.9f, 6.9f, -34.9f)
                reflectiveCurveTo(300.9f, 352f, 288f, 352f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -336f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-32f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 336f)
                lineToRelative(-64f, 0f)
                curveToRelative(-12.9f, 0f, -24.6f, 7.8f, -29.6f, 19.8f)
                reflectiveCurveTo(0.2f, 397.5f, 9.4f, 406.6f)
                lineToRelative(128f, 128f)
                close()
            }
        }.build()
        return _LongArrowAltDown!!
    }

@Suppress("ObjectPropertyName")
private var _LongArrowAltDown: ImageVector? = null
