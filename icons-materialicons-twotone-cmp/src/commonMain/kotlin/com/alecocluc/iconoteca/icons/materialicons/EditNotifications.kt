package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.EditNotifications: ImageVector
    get() {
        if (_EditNotifications != null) {
            return _EditNotifications!!
        }
        _EditNotifications = ImageVector.Builder(
            name = "EditNotifications",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(16f, 14.2f)
                lineToRelative(-0.8f, 0.8f)
                horizontalLineToRelative(-4.6f)
                verticalLineToRelative(-4.6f)
                lineToRelative(3.68f, -3.68f)
                arcTo(3.89f, 3.89f, 0f, false, false, 12f, 6f)
                curveToRelative(-2.21f, 0f, -4f, 1.79f, -4f, 4f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2.8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.58f, 6.25f)
                lineToRelative(1.77f, 1.77f)
                lineTo(14.37f, 13f)
                horizontalLineTo(12.6f)
                verticalLineToRelative(-1.77f)
                lineToRelative(4.98f, -4.98f)
                close()
                moveToRelative(3.27f, -0.44f)
                lineToRelative(-1.06f, -1.06f)
                curveToRelative(-0.2f, -0.2f, -0.51f, -0.2f, -0.71f, 0f)
                lineToRelative(-0.85f, 0.85f)
                lineTo(20f, 7.37f)
                lineToRelative(0.85f, -0.85f)
                curveToRelative(0.2f, -0.2f, 0.2f, -0.52f, 0f, -0.71f)
                close()
                moveTo(18f, 12.2f)
                verticalLineTo(17f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -2.79f, 1.91f, -5.14f, 4.5f, -5.8f)
                verticalLineToRelative(-0.7f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.7f)
                curveToRelative(0.82f, 0.21f, 1.57f, 0.59f, 2.21f, 1.09f)
                lineToRelative(-1.43f, 1.43f)
                arcTo(3.89f, 3.89f, 0f, false, false, 12f, 6f)
                curveToRelative(-2.21f, 0f, -4f, 1.79f, -4f, 4f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2.8f)
                lineToRelative(2f, -2f)
                close()
                moveTo(10f, 20f)
                horizontalLineToRelative(4f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
            }
        }.build()
        return _EditNotifications!!
    }

@Suppress("ObjectPropertyName")
private var _EditNotifications: ImageVector? = null
