package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Percentage: ImageVector
    get() {
        if (_Percentage != null) {
            return _Percentage!!
        }
        _Percentage = ImageVector.Builder(
            name = "Percentage",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 128f)
                arcToRelative(96f, 96f, 0f, true, false, -192f, 0f)
                arcToRelative(96f, 96f, 0f, true, false, 192f, 0f)
                close()
                moveTo(448f, 384f)
                arcToRelative(96f, 96f, 0f, true, false, -192f, 0f)
                arcToRelative(96f, 96f, 0f, true, false, 192f, 0f)
                close()
                moveTo(438.6f, 86.6f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(-32.8f, -12.5f, -45.3f, 0f)
                lineToRelative(-384f, 384f)
                curveToRelative(-12.5f, 12.5f, -12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(32.8f, 12.5f, 45.3f, 0f)
                lineToRelative(384f, -384f)
                close()
            }
        }.build()
        return _Percentage!!
    }

@Suppress("ObjectPropertyName")
private var _Percentage: ImageVector? = null
