package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LayerDiagonalPerson24: ImageVector
    get() {
        if (_LayerDiagonalPerson24 != null) {
            return _LayerDiagonalPerson24!!
        }
        _LayerDiagonalPerson24 = ImageVector.Builder(
            name = "LayerDiagonalPerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF1B44B1), start = Offset(2.43f, 4.62f), end = Offset(12.05f, 13.17f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 4.24f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.02f, -2.12f)
                lineTo(4.14f, 4.6f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.65f)
                verticalLineToRelative(6.11f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 3.02f, 2.12f)
                lineToRelative(7.83f, -2.84f)
                curveToRelative(0.69f, -0.25f, 1.15f, -0.9f, 1.15f, -1.64f)
                verticalLineTo(4.24f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(6.43f, 7.62f), end = Offset(16.05f, 16.17f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18f, 7.24f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.02f, -2.12f)
                lineTo(8.14f, 7.6f)
                arcTo(3.25f, 3.25f, 0f, false, false, 6f, 10.65f)
                verticalLineToRelative(6.11f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 3.02f, 2.12f)
                lineToRelative(7.83f, -2.84f)
                curveToRelative(0.69f, -0.25f, 1.15f, -0.9f, 1.15f, -1.64f)
                verticalLineTo(7.24f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF58AAFE), start = Offset(10.43f, 10.62f), end = Offset(20.05f, 19.17f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22f, 10.24f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.02f, -2.12f)
                lineToRelative(-6.84f, 2.48f)
                arcTo(3.25f, 3.25f, 0f, false, false, 10f, 13.65f)
                verticalLineToRelative(6.11f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 3.02f, 2.12f)
                lineToRelative(7.83f, -2.84f)
                curveToRelative(0.69f, -0.25f, 1.15f, -0.9f, 1.15f, -1.64f)
                verticalLineToRelative(-7.16f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(16.14f, 18.66f), end = Offset(17.9f, 23.72f), tileMode = TileMode.Clamp),
            ) {
                moveTo(23f, 19.88f)
                curveToRelative(0f, 1.55f, -1.29f, 3.12f, -4.5f, 3.12f)
                reflectiveCurveTo(14f, 21.44f, 14f, 19.87f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.98f, 0.8f, -1.77f, 1.77f, -1.77f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.98f, 0f, 1.77f, 0.8f, 1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(17.19f, 12.66f), end = Offset(19.74f, 16.73f), tileMode = TileMode.Clamp),
            ) {
                moveTo(21f, 14.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
            }
        }.build()
        return _LayerDiagonalPerson24!!
    }

@Suppress("ObjectPropertyName")
private var _LayerDiagonalPerson24: ImageVector? = null
