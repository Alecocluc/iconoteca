package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.AngleDown: ImageVector
    get() {
        if (_AngleDown != null) {
            return _AngleDown!!
        }
        _AngleDown = ImageVector.Builder(
            name = "AngleDown",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(169.4f, 374.6f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                lineToRelative(160f, -160f)
                curveToRelative(12.5f, -12.5f, 12.5f, -32.8f, 0f, -45.3f)
                reflectiveCurveToRelative(-32.8f, -12.5f, -45.3f, 0f)
                lineTo(192f, 306.7f)
                lineTo(54.6f, 169.4f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(160f, 160f)
                close()
            }
        }.build()
        return _AngleDown!!
    }

@Suppress("ObjectPropertyName")
private var _AngleDown: ImageVector? = null
