package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DiagramNext: ImageVector
    get() {
        if (_DiagramNext != null) {
            return _DiagramNext!!
        }
        _DiagramNext = ImageVector.Builder(
            name = "DiagramNext",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 224f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-32f, 0f)
                curveToRelative(-6.5f, 0f, -12.3f, 3.9f, -14.8f, 9.9f)
                reflectiveCurveToRelative(-1.1f, 12.9f, 3.5f, 17.4f)
                lineToRelative(64f, 64f)
                curveToRelative(6.2f, 6.2f, 16.4f, 6.2f, 22.6f, 0f)
                lineToRelative(64f, -64f)
                curveToRelative(4.6f, -4.6f, 5.9f, -11.5f, 3.5f, -17.4f)
                reflectiveCurveTo(294.5f, 288f, 288f, 288f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(128f, 0f)
                close()
                moveTo(64f, 288f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-34f, 0f)
                curveToRelative(5.6f, 21.7f, -0.5f, 45.1f, -16.7f, 61.3f)
                lineToRelative(-64f, 64f)
                curveToRelative(-25f, 25f, -65.5f, 25f, -90.5f, 0f)
                lineToRelative(-64f, -64f)
                curveTo(98.6f, 333.1f, 92.4f, 309.7f, 98f, 288f)
                lineToRelative(-34f, 0f)
                close()
            }
        }.build()
        return _DiagramNext!!
    }

@Suppress("ObjectPropertyName")
private var _DiagramNext: ImageVector? = null
