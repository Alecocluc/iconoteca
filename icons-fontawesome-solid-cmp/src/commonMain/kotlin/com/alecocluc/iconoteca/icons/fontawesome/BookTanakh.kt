package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BookTanakh: ImageVector
    get() {
        if (_BookTanakh != null) {
            return _BookTanakh!!
        }
        _BookTanakh = ImageVector.Builder(
            name = "BookTanakh",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352f, 512f)
                lineTo(32f, 512f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(0f, -66.7f)
                curveTo(13.4f, 374.7f, 0f, 356.9f, 0f, 336f)
                lineTo(0f, 48f)
                curveTo(0f, 21.5f, 21.5f, 0f, 48f, 0f)
                lineTo(352f, 0f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 53f, -43f, 96f, -96f, 96f)
                close()
                moveToRelative(32f, -96f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-256f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                close()
                moveTo(113.9f, 229f)
                curveToRelative(-1.2f, 2f, -1.9f, 4.2f, -1.9f, 6.6f)
                curveToRelative(0f, 6.9f, 5.6f, 12.5f, 12.5f, 12.5f)
                lineToRelative(56.9f, 0f)
                lineToRelative(30.5f, 49.2f)
                curveToRelative(2.6f, 4.2f, 7.2f, 6.8f, 12.2f, 6.8f)
                reflectiveCurveToRelative(9.6f, -2.6f, 12.2f, -6.8f)
                lineToRelative(30.5f, -49.2f)
                lineToRelative(56.9f, 0f)
                curveToRelative(6.9f, 0f, 12.5f, -5.6f, 12.5f, -12.5f)
                curveToRelative(0f, -2.3f, -0.6f, -4.6f, -1.9f, -6.6f)
                lineToRelative(-27.8f, -45f)
                lineToRelative(27.8f, -45f)
                curveToRelative(1.2f, -2f, 1.9f, -4.2f, 1.9f, -6.6f)
                curveToRelative(0f, -6.9f, -5.6f, -12.5f, -12.5f, -12.5f)
                lineToRelative(-56.9f, 0f)
                lineToRelative(-30.5f, -49.2f)
                curveTo(233.6f, 66.6f, 229f, 64f, 224f, 64f)
                reflectiveCurveToRelative(-9.6f, 2.6f, -12.2f, 6.8f)
                lineToRelative(-30.5f, 49.2f)
                lineToRelative(-56.9f, 0f)
                curveToRelative(-6.9f, 0f, -12.5f, 5.6f, -12.5f, 12.5f)
                curveToRelative(0f, 2.3f, 0.6f, 4.6f, 1.9f, 6.6f)
                lineToRelative(27.8f, 45f)
                lineToRelative(-27.8f, 45f)
                close()
            }
        }.build()
        return _BookTanakh!!
    }

@Suppress("ObjectPropertyName")
private var _BookTanakh: ImageVector? = null
