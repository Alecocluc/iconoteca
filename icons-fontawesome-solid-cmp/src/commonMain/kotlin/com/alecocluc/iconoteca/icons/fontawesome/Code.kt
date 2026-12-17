package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Code: ImageVector
    get() {
        if (_Code != null) {
            return _Code!!
        }
        _Code = ImageVector.Builder(
            name = "Code",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360.8f, 1.2f)
                curveToRelative(-17f, -4.9f, -34.7f, 5f, -39.6f, 22f)
                lineToRelative(-128f, 448f)
                curveToRelative(-4.9f, 17f, 5f, 34.7f, 22f, 39.6f)
                reflectiveCurveToRelative(34.7f, -5f, 39.6f, -22f)
                lineToRelative(128f, -448f)
                curveToRelative(4.9f, -17f, -5f, -34.7f, -22f, -39.6f)
                close()
                moveToRelative(64.6f, 136.1f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(73.4f, 73.4f)
                lineToRelative(-73.4f, 73.4f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(32.8f, 12.5f, 45.3f, 0f)
                lineToRelative(96f, -96f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(-96f, -96f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                close()
                moveToRelative(-274.7f, 0f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-96f, 96f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(96f, 96f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, -32.8f, 0f, -45.3f)
                lineTo(77.3f, 256f)
                lineTo(150.6f, 182.6f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                close()
            }
        }.build()
        return _Code!!
    }

@Suppress("ObjectPropertyName")
private var _Code: ImageVector? = null
