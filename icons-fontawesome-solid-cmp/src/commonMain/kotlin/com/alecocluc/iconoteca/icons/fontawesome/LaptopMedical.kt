package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LaptopMedical: ImageVector
    get() {
        if (_LaptopMedical != null) {
            return _LaptopMedical!!
        }
        _LaptopMedical = ImageVector.Builder(
            name = "LaptopMedical",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 96f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 240f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -240f)
                lineToRelative(-384f, 0f)
                lineToRelative(0f, 240f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -240f)
                close()
                moveTo(0f, 403.2f)
                curveTo(0f, 392.6f, 8.6f, 384f, 19.2f, 384f)
                lineToRelative(601.6f, 0f)
                curveToRelative(10.6f, 0f, 19.2f, 8.6f, 19.2f, 19.2f)
                curveToRelative(0f, 42.4f, -34.4f, 76.8f, -76.8f, 76.8f)
                lineTo(76.8f, 480f)
                curveTo(34.4f, 480f, 0f, 445.6f, 0f, 403.2f)
                close()
                moveTo(288f, 160f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 40f)
                lineToRelative(40f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-40f, 0f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -40f)
                lineToRelative(-40f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(40f, 0f)
                lineToRelative(0f, -40f)
                close()
            }
        }.build()
        return _LaptopMedical!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopMedical: ImageVector? = null
