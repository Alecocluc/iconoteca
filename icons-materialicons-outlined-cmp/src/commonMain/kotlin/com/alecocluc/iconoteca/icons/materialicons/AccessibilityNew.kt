package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.AccessibilityNew: ImageVector
    get() {
        if (_AccessibilityNew != null) {
            return _AccessibilityNew!!
        }
        _AccessibilityNew = ImageVector.Builder(
            name = "AccessibilityNew",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 6f)
                curveToRelative(-2.61f, 0.7f, -5.67f, 1f, -8.5f, 1f)
                reflectiveCurveToRelative(-5.89f, -0.3f, -8.5f, -1f)
                lineTo(3f, 8f)
                curveToRelative(1.86f, 0.5f, 4f, 0.83f, 6f, 1f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                curveToRelative(2f, -0.17f, 4.14f, -0.5f, 6f, -1f)
                lineToRelative(-0.5f, -2f)
                close()
                moveTo(12f, 6f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
            }
        }.build()
        return _AccessibilityNew!!
    }

@Suppress("ObjectPropertyName")
private var _AccessibilityNew: ImageVector? = null
