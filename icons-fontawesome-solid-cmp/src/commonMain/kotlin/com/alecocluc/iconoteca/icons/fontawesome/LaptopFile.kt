package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LaptopFile: ImageVector
    get() {
        if (_LaptopFile != null) {
            return _LaptopFile!!
        }
        _LaptopFile = ImageVector.Builder(
            name = "LaptopFile",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 64f)
                curveTo(64f, 28.7f, 92.7f, 0f, 128f, 0f)
                lineTo(416f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 48f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(-288f, 0f)
                lineToRelative(0f, 192f)
                lineToRelative(112f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(-163.2f, 0f)
                curveTo(34.4f, 352f, 0f, 317.6f, 0f, 275.2f)
                curveTo(0f, 264.6f, 8.6f, 256f, 19.2f, 256f)
                lineTo(64f, 256f)
                lineTo(64f, 64f)
                close()
                moveTo(529.9f, 257.9f)
                curveToRelative(9f, 9f, 14.1f, 21.2f, 14.1f, 33.9f)
                lineTo(544f, 464f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-160f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(76.1f, 0f)
                curveToRelative(12.7f, 0f, 24.9f, 5.1f, 33.9f, 14.1f)
                curveToRelative(20f, 20f, 47.9f, 47.9f, 83.9f, 83.9f)
                close()
                moveTo(416f, 272f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(60.1f, 0f)
                lineToRelative(-76.1f, -76.1f)
                lineToRelative(0f, 60.1f)
                close()
            }
        }.build()
        return _LaptopFile!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopFile: ImageVector? = null
