package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Heart: ImageVector
    get() {
        if (_Heart != null) {
            return _Heart!!
        }
        _Heart = ImageVector.Builder(
            name = "Heart",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(241f, 87.1f)
                lineToRelative(15f, 20.7f)
                lineToRelative(15f, -20.7f)
                curveTo(296f, 52.5f, 336.2f, 32f, 378.9f, 32f)
                curveTo(452.4f, 32f, 512f, 91.6f, 512f, 165.1f)
                lineToRelative(0f, 2.6f)
                curveToRelative(0f, 112.2f, -139.9f, 242.5f, -212.9f, 298.2f)
                curveToRelative(-12.4f, 9.4f, -27.6f, 14.1f, -43.1f, 14.1f)
                reflectiveCurveToRelative(-30.8f, -4.6f, -43.1f, -14.1f)
                curveTo(139.9f, 410.2f, 0f, 279.9f, 0f, 167.7f)
                lineToRelative(0f, -2.6f)
                curveTo(0f, 91.6f, 59.6f, 32f, 133.1f, 32f)
                curveTo(175.8f, 32f, 216f, 52.5f, 241f, 87.1f)
                close()
            }
        }.build()
        return _Heart!!
    }

@Suppress("ObjectPropertyName")
private var _Heart: ImageVector? = null
