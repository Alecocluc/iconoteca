package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserClock: ImageVector
    get() {
        if (_UserClock != null) {
            return _UserClock!!
        }
        _UserClock = ImageVector.Builder(
            name = "UserClock",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 8f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, 240f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, -240f)
                close()
                moveTo(194.3f, 304f)
                lineToRelative(59.4f, 0f)
                curveToRelative(3.9f, 0f, 7.9f, 0.1f, 11.8f, 0.4f)
                curveToRelative(-16.2f, 28.2f, -25.5f, 60.8f, -25.5f, 95.6f)
                curveToRelative(0f, 41.8f, 13.4f, 80.5f, 36f, 112f)
                lineTo(45.7f, 512f)
                curveTo(29.3f, 512f, 16f, 498.7f, 16f, 482.3f)
                curveTo(16f, 383.8f, 95.8f, 304f, 194.3f, 304f)
                close()
                moveTo(288f, 400f)
                arcToRelative(144f, 144f, 0f, true, true, 288f, 0f)
                arcToRelative(144f, 144f, 0f, true, true, -288f, 0f)
                close()
                moveToRelative(144f, -80f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(48f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                reflectiveCurveToRelative(-7.2f, -16f, -16f, -16f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                close()
            }
        }.build()
        return _UserClock!!
    }

@Suppress("ObjectPropertyName")
private var _UserClock: ImageVector? = null
