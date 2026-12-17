package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonFeedback16: ImageVector
    get() {
        if (_PersonFeedback16 != null) {
            return _PersonFeedback16!!
        }
        _PersonFeedback16 = ImageVector.Builder(
            name = "PersonFeedback16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(2.9f, 9.66f), end = Offset(4.83f, 14.58f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.5f, 9f)
                horizontalLineToRelative(-5f)
                curveTo(1.67f, 9f, 1f, 9.67f, 1f, 10.5f)
                curveToRelative(0f, 1.12f, 0.46f, 2.01f, 1.21f, 2.61f)
                curveToRelative(0.74f, 0.6f, 1.74f, 0.89f, 2.79f, 0.89f)
                reflectiveCurveToRelative(2.05f, -0.29f, 2.79f, -0.89f)
                curveToRelative(0.75f, -0.6f, 1.21f, -1.5f, 1.21f, -2.61f)
                curveTo(9f, 9.67f, 8.33f, 9f, 7.5f, 9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(5f, 8.4f), end = Offset(7.72f, 16.55f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.5f, 9f)
                horizontalLineToRelative(-5f)
                curveTo(1.67f, 9f, 1f, 9.67f, 1f, 10.5f)
                curveToRelative(0f, 1.12f, 0.46f, 2.01f, 1.21f, 2.61f)
                curveToRelative(0.74f, 0.6f, 1.74f, 0.89f, 2.79f, 0.89f)
                reflectiveCurveToRelative(2.05f, -0.29f, 2.79f, -0.89f)
                curveToRelative(0.75f, -0.6f, 1.21f, -1.5f, 1.21f, -2.61f)
                curveTo(9f, 9.67f, 8.33f, 9f, 7.5f, 9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(3.95f, 4.53f), end = Offset(5.99f, 7.79f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 4f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFAB500), 0.54f to Color(0xFFFE8401), 1f to Color(0xFFFB5937), center = Offset(6.3833f, -1.0008f), radius = 12.4188f, tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 1f)
                curveTo(8.67f, 1f, 8f, 1.67f, 8f, 2.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.65f, 0.42f, 1.2f, 1f, 1.41f)
                verticalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.82f, 0.38f)
                lineTo(11.48f, 6f)
                horizontalLineToRelative(2.02f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _PersonFeedback16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonFeedback16: ImageVector? = null
