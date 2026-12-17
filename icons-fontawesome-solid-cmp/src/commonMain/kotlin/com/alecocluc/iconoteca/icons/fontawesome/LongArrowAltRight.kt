package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LongArrowAltRight: ImageVector
    get() {
        if (_LongArrowAltRight != null) {
            return _LongArrowAltRight!!
        }
        _LongArrowAltRight = ImageVector.Builder(
            name = "LongArrowAltRight",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(566.6f, 233.4f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(-128f, 128f)
                curveToRelative(-9.2f, 9.2f, -22.9f, 11.9f, -34.9f, 6.9f)
                reflectiveCurveTo(384f, 396.9f, 384f, 384f)
                lineToRelative(0f, -64f)
                lineToRelative(-336f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(336f, 0f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -12.9f, 7.8f, -24.6f, 19.8f, -29.6f)
                reflectiveCurveToRelative(25.7f, -2.2f, 34.9f, 6.9f)
                lineToRelative(128f, 128f)
                close()
            }
        }.build()
        return _LongArrowAltRight!!
    }

@Suppress("ObjectPropertyName")
private var _LongArrowAltRight: ImageVector? = null
