package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Guest32: ImageVector
    get() {
        if (_Guest32 != null) {
            return _Guest32!!
        }
        _Guest32 = ImageVector.Builder(
            name = "Guest32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF36DFF1), 0.22f to Color(0xFF35DAF1), 1f to Color(0xFF2764E7), start = Offset(-2.33f, -4.12f), end = Offset(25.84f, 21.73f), tileMode = TileMode.Clamp),
            ) {
                moveTo(23.5f, 2f)
                arcTo(3.5f, 3.5f, 0f, false, true, 27f, 5.5f)
                verticalLineToRelative(21f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 26.5f)
                verticalLineToRelative(-21f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 2f)
                horizontalLineToRelative(15f)
                close()
                moveTo(14f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.55f to Color(0x00FF6CE8), 1f to Color(0xFFFF6CE8), start = Offset(19.4f, 5.44f), end = Offset(27.89f, 33.88f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(23.5f, 2f)
                arcTo(3.5f, 3.5f, 0f, false, true, 27f, 5.5f)
                verticalLineToRelative(21f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 26.5f)
                verticalLineToRelative(-21f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 2f)
                horizontalLineToRelative(15f)
                close()
                moveTo(14f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(25.76f, 33f), end = Offset(18.62f, 8.69f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(12.1f, 20f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, -2.6f, 2.6f)
                curveToRelative(0f, 1.55f, 0.84f, 2.7f, 2.07f, 3.41f)
                curveToRelative(1.19f, 0.7f, 2.76f, 0.99f, 4.43f, 0.99f)
                reflectiveCurveToRelative(3.24f, -0.3f, 4.43f, -0.99f)
                arcToRelative(3.86f, 3.86f, 0f, false, false, 2.07f, -3.42f)
                arcTo(2.6f, 2.6f, 0f, false, false, 19.9f, 20f)
                horizontalLineToRelative(-7.8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(22f, 25.86f), end = Offset(9.32f, 2.59f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(12f, 15f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
            }
        }.build()
        return _Guest32!!
    }

@Suppress("ObjectPropertyName")
private var _Guest32: ImageVector? = null
