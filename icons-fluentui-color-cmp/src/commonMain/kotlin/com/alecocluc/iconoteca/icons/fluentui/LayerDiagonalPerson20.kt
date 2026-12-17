package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.LayerDiagonalPerson20: ImageVector
    get() {
        if (_LayerDiagonalPerson20 != null) {
            return _LayerDiagonalPerson20!!
        }
        _LayerDiagonalPerson20 = ImageVector.Builder(
            name = "LayerDiagonalPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF1B44B1), start = Offset(2.34f, 4.24f), end = Offset(10.48f, 10.92f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.5f, 3.49f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.06f, -1.4f)
                lineTo(3.56f, 4.49f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.8f)
                verticalLineToRelative(5.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.07f, 1.4f)
                lineToRelative(6.5f, -2.68f)
                curveToRelative(0.56f, -0.23f, 0.93f, -0.78f, 0.93f, -1.39f)
                verticalLineTo(3.49f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(5.34f, 6.24f), end = Offset(13.48f, 12.92f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.5f, 5.49f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.06f, -1.4f)
                lineToRelative(-6.2f, 2.52f)
                arcTo(2f, 2f, 0f, false, false, 5f, 8.46f)
                verticalLineToRelative(6.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.07f, 1.38f)
                lineToRelative(6.5f, -2.67f)
                curveToRelative(0.56f, -0.23f, 0.93f, -0.78f, 0.93f, -1.39f)
                verticalLineTo(5.49f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF58AAFE), start = Offset(9.32f, 8.24f), end = Offset(17.37f, 14.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18f, 7.49f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.06f, -1.4f)
                lineToRelative(-6f, 2.44f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9f, 9.93f)
                verticalLineToRelative(6.58f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.06f, 1.4f)
                lineToRelative(6f, -2.44f)
                curveToRelative(0.57f, -0.23f, 0.94f, -0.78f, 0.94f, -1.4f)
                verticalLineTo(7.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(13.66f, 15.53f), end = Offset(15.1f, 19.55f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 16.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(12f, 17.75f, 12f, 16.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(14.45f, 10.53f), end = Offset(16.49f, 13.79f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _LayerDiagonalPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _LayerDiagonalPerson20: ImageVector? = null
