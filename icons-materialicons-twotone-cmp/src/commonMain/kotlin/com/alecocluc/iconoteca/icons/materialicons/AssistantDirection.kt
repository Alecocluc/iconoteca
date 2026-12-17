package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AssistantDirection: ImageVector
    get() {
        if (_AssistantDirection != null) {
            return _AssistantDirection!!
        }
        _AssistantDirection = ImageVector.Builder(
            name = "AssistantDirection",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 3f)
                curveToRelative(-4.99f, 0f, -9f, 4.01f, -9f, 9f)
                reflectiveCurveToRelative(4.01f, 9f, 9f, 9f)
                reflectiveCurveToRelative(9f, -4.01f, 9f, -9f)
                reflectiveCurveToRelative(-4.01f, -9f, -9f, -9f)
                close()
                moveToRelative(0.54f, 16.8f)
                curveToRelative(-0.35f, 0.27f, -0.79f, 0.27f, -1.15f, 0f)
                lineTo(4.2f, 12.58f)
                arcToRelative(0.932f, 0.932f, 0f, false, true, 0f, -1.16f)
                lineToRelative(7.19f, -7.22f)
                curveToRelative(0.35f, -0.27f, 0.79f, -0.27f, 1.15f, 0f)
                lineToRelative(7.19f, 7.22f)
                curveToRelative(0.36f, 0.27f, 0.36f, 0.8f, 0f, 1.16f)
                lineToRelative(-7.19f, 7.22f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 1f)
                curveTo(5.9f, 1f, 1f, 5.9f, 1f, 12f)
                reflectiveCurveToRelative(4.9f, 11f, 11f, 11f)
                reflectiveCurveToRelative(11f, -4.9f, 11f, -11f)
                reflectiveCurveTo(18.1f, 1f, 12f, 1f)
                close()
                moveToRelative(0f, 20f)
                curveToRelative(-4.99f, 0f, -9f, -4.01f, -9f, -9f)
                reflectiveCurveToRelative(4.01f, -9f, 9f, -9f)
                reflectiveCurveToRelative(9f, 4.01f, 9f, 9f)
                reflectiveCurveToRelative(-4.01f, 9f, -9f, 9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.73f, 11.42f)
                lineTo(12.54f, 4.2f)
                curveToRelative(-0.36f, -0.27f, -0.8f, -0.27f, -1.15f, 0f)
                lineTo(4.2f, 11.42f)
                curveToRelative(-0.27f, 0.36f, -0.27f, 0.8f, 0f, 1.16f)
                lineToRelative(7.19f, 7.22f)
                curveToRelative(0.36f, 0.27f, 0.8f, 0.27f, 1.15f, 0f)
                lineToRelative(7.19f, -7.22f)
                curveToRelative(0.36f, -0.36f, 0.36f, -0.89f, 0f, -1.16f)
                close()
                moveTo(13.5f, 14.5f)
                verticalLineTo(12f)
                horizontalLineTo(10f)
                verticalLineToRelative(3f)
                horizontalLineTo(8f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.6f, 0.4f, -1f, 1f, -1f)
                horizontalLineToRelative(4.5f)
                verticalLineTo(7.5f)
                lineTo(17f, 11f)
                lineToRelative(-3.5f, 3.5f)
                close()
            }
        }.build()
        return _AssistantDirection!!
    }

@Suppress("ObjectPropertyName")
private var _AssistantDirection: ImageVector? = null
