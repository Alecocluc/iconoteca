package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Warehouse: ImageVector
    get() {
        if (_Warehouse != null) {
            return _Warehouse!!
        }
        _Warehouse = ImageVector.Builder(
            name = "Warehouse",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 142.1f)
                lineTo(0f, 480f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -240f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(384f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 240f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -337.9f)
                curveToRelative(0f, -27.5f, -17.6f, -52f, -43.8f, -60.7f)
                lineTo(303.2f, 5.1f)
                curveToRelative(-9.9f, -3.3f, -20.5f, -3.3f, -30.4f, 0f)
                lineTo(43.8f, 81.4f)
                curveTo(17.6f, 90.1f, 0f, 114.6f, 0f, 142.1f)
                close()
                moveTo(464f, 256f)
                lineToRelative(-352f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(352f, 0f)
                lineToRelative(0f, -64f)
                close()
                moveTo(112f, 416f)
                lineToRelative(352f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-352f, 0f)
                lineToRelative(0f, 64f)
                close()
                moveToRelative(352f, 32f)
                lineToRelative(-352f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(352f, 0f)
                lineToRelative(0f, -64f)
                close()
            }
        }.build()
        return _Warehouse!!
    }

@Suppress("ObjectPropertyName")
private var _Warehouse: ImageVector? = null
