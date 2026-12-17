package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DiagramPredecessor: ImageVector
    get() {
        if (_DiagramPredecessor != null) {
            return _DiagramPredecessor!!
        }
        _DiagramPredecessor = ImageVector.Builder(
            name = "DiagramPredecessor",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(289.2f, 137.9f)
                curveToRelative(2.5f, -6f, 8.3f, -9.9f, 14.8f, -9.9f)
                lineToRelative(40f, 0f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                lineToRelative(-98f, 0f)
                curveToRelative(1.3f, 5.1f, 2f, 10.5f, 2f, 16f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-96f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(256f, 0f)
                curveToRelative(39.8f, 0f, 72f, 32.2f, 72f, 72f)
                lineToRelative(0f, 24f)
                lineToRelative(40f, 0f)
                curveToRelative(6.5f, 0f, 12.3f, 3.9f, 14.8f, 9.9f)
                reflectiveCurveToRelative(1.1f, 12.9f, -3.5f, 17.4f)
                lineToRelative(-64f, 64f)
                curveToRelative(-6.2f, 6.2f, -16.4f, 6.2f, -22.6f, 0f)
                lineToRelative(-64f, -64f)
                curveToRelative(-4.6f, -4.6f, -5.9f, -11.5f, -3.5f, -17.4f)
                close()
                moveTo(384f, 352f)
                lineToRelative(-320f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(320f, 0f)
                lineToRelative(0f, -64f)
                close()
                moveToRelative(64f, 64f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 64f)
                close()
            }
        }.build()
        return _DiagramPredecessor!!
    }

@Suppress("ObjectPropertyName")
private var _DiagramPredecessor: ImageVector? = null
