package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LayerDiagonalPerson16: ImageVector
    get() {
        if (_LayerDiagonalPerson16 != null) {
            return _LayerDiagonalPerson16!!
        }
        _LayerDiagonalPerson16 = ImageVector.Builder(
            name = "LayerDiagonalPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF1B44B1), start = Offset(0.29f, 1.88f), end = Offset(7.06f, 7.53f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 1.52f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.9f, 0.14f)
                lineTo(1.53f, 2.02f)
                arcTo(2.5f, 2.5f, 0f, false, false, 0f, 4.32f)
                verticalLineToRelative(4.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.1f, 1.38f)
                lineToRelative(5f, -2.14f)
                curveToRelative(0.54f, -0.24f, 0.9f, -0.78f, 0.9f, -1.38f)
                verticalLineTo(1.52f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(3.29f, 3.88f), end = Offset(10.06f, 9.53f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 3.52f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, -1.38f)
                lineTo(4.53f, 4.02f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 6.32f)
                verticalLineToRelative(4.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.1f, 1.38f)
                lineToRelative(5f, -2.14f)
                curveToRelative(0.54f, -0.24f, 0.9f, -0.78f, 0.9f, -1.38f)
                verticalLineTo(3.52f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF58AAFE), start = Offset(6.29f, 5.88f), end = Offset(13.06f, 11.53f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 5.52f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, -1.38f)
                lineTo(7.53f, 6.02f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6f, 8.32f)
                verticalLineToRelative(4.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.1f, 1.38f)
                lineToRelative(5f, -2.14f)
                curveToRelative(0.54f, -0.24f, 0.9f, -0.78f, 0.9f, -1.38f)
                verticalLineTo(5.52f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(10.66f, 12.53f), end = Offset(12.1f, 16.55f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 13.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(9f, 14.75f, 9f, 13.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(11.45f, 7.53f), end = Offset(13.49f, 10.79f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.5f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _LayerDiagonalPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _LayerDiagonalPerson16: ImageVector? = null
