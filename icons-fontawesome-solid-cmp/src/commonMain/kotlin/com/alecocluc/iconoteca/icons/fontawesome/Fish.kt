package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Fish: ImageVector
    get() {
        if (_Fish != null) {
            return _Fish!!
        }
        _Fish = ImageVector.Builder(
            name = "Fish",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180.5f, 141.5f)
                curveTo(219.7f, 108.5f, 272.6f, 80f, 336f, 80f)
                reflectiveCurveToRelative(116.3f, 28.5f, 155.5f, 61.5f)
                curveToRelative(39.1f, 33f, 66.9f, 72.4f, 81f, 99.8f)
                curveToRelative(4.7f, 9.2f, 4.7f, 20.1f, 0f, 29.3f)
                curveToRelative(-14.1f, 27.4f, -41.9f, 66.8f, -81f, 99.8f)
                curveToRelative(-39.2f, 33.1f, -92f, 61.5f, -155.5f, 61.5f)
                reflectiveCurveToRelative(-116.3f, -28.5f, -155.5f, -61.5f)
                curveToRelative(-16.2f, -13.7f, -30.5f, -28.5f, -42.7f, -43.1f)
                lineTo(48.1f, 379.6f)
                curveToRelative(-12.5f, 7.3f, -28.4f, 5.3f, -38.7f, -4.9f)
                reflectiveCurveToRelative(-12.4f, -26f, -5.3f, -38.6f)
                lineTo(50f, 256f)
                lineTo(4.2f, 175.9f)
                curveToRelative(-7.2f, -12.6f, -5f, -28.4f, 5.3f, -38.6f)
                reflectiveCurveToRelative(26.1f, -12.2f, 38.7f, -4.9f)
                lineToRelative(89.7f, 52.3f)
                curveToRelative(12.2f, -14.6f, 26.5f, -29.4f, 42.7f, -43.1f)
                close()
                moveTo(448f, 256f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
            }
        }.build()
        return _Fish!!
    }

@Suppress("ObjectPropertyName")
private var _Fish: ImageVector? = null
