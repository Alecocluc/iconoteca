package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Guest28: ImageVector
    get() {
        if (_Guest28 != null) {
            return _Guest28!!
        }
        _Guest28 = ImageVector.Builder(
            name = "Guest28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 0.22f to Color(0xFF35DAF1), 1f to Color(0xFF2764E7), start = Offset(-1f, -3.25f), end = Offset(23.03f, 17.8f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.25f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23f, 4.75f)
                verticalLineToRelative(18.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20.25f, 26f)
                horizontalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5f, 23.25f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.75f, 2f)
                horizontalLineToRelative(12.5f)
                close()
                moveToRelative(-7.5f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.55f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(16.79f, 4.95f), end = Offset(24.35f, 29.13f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(20.25f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23f, 4.75f)
                verticalLineToRelative(18.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20.25f, 26f)
                horizontalLineTo(7.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5f, 23.25f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.75f, 2f)
                horizontalLineToRelative(12.5f)
                close()
                moveToRelative(-7.5f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(22.25f, 28.07f), end = Offset(15.1f, 5.86f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(10.84f, 16f)
                arcToRelative(2.34f, 2.34f, 0f, false, false, -2.34f, 2.34f)
                curveToRelative(0f, 1.4f, 0.64f, 2.48f, 1.69f, 3.18f)
                curveToRelative(1.01f, 0.68f, 2.36f, 0.98f, 3.81f, 0.98f)
                curveToRelative(1.45f, 0f, 2.8f, -0.3f, 3.81f, -0.98f)
                arcToRelative(3.69f, 3.69f, 0f, false, false, 1.69f, -3.18f)
                curveToRelative(0f, -1.3f, -1.05f, -2.34f, -2.34f, -2.34f)
                horizontalLineToRelative(-6.32f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(18.88f, 20.57f), end = Offset(8.57f, 1.67f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(10.75f, 11.75f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, 6.5f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.5f, 0f)
                close()
            }
        }.build()
        return _Guest28!!
    }

@Suppress("ObjectPropertyName")
private var _Guest28: ImageVector? = null
