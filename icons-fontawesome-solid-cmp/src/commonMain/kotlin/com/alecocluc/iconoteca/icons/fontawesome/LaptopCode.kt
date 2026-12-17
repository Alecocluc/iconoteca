package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LaptopCode: ImageVector
    get() {
        if (_LaptopCode != null) {
            return _LaptopCode!!
        }
        _LaptopCode = ImageVector.Builder(
            name = "LaptopCode",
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
                moveTo(281f, 209f)
                lineToRelative(-31f, 31f)
                lineToRelative(31f, 31f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(-24.6f, 9.4f, -33.9f, 0f)
                lineToRelative(-48f, -48f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(48f, -48f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, 24.6f, 0f, 33.9f)
                close()
                moveTo(393f, 175f)
                lineToRelative(48f, 48f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-48f, 48f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(31f, -31f)
                lineToRelative(-31f, -31f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                close()
            }
        }.build()
        return _LaptopCode!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopCode: ImageVector? = null
