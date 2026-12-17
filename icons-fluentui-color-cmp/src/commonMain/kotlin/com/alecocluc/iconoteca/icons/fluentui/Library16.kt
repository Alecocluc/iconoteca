package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Library16: ImageVector
    get() {
        if (_Library16 != null) {
            return _Library16!!
        }
        _Library16 = ImageVector.Builder(
            name = "Library16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF2764E7), start = Offset(4.47f, 3.99f), end = Offset(5.64f, 17.42f), tileMode = TileMode.Clamp),
            ) {
                moveTo(1f, 3.25f)
                curveTo(1f, 2.55f, 1.56f, 2f, 2.25f, 2f)
                horizontalLineToRelative(0.5f)
                curveTo(3.44f, 2f, 4f, 2.56f, 4f, 3.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.68f, -0.56f, 1.24f, -1.25f, 1.24f)
                horizontalLineToRelative(-0.5f)
                curveTo(1.55f, 14f, 1f, 13.43f, 1f, 12.74f)
                verticalLineToRelative(-9.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF2764E7), start = Offset(4.47f, 3.99f), end = Offset(5.64f, 17.42f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 3.25f)
                curveTo(5f, 2.55f, 5.56f, 2f, 6.25f, 2f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.68f, 0f, 1.24f, 0.56f, 1.24f, 1.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.68f, -0.56f, 1.24f, -1.24f, 1.24f)
                horizontalLineToRelative(-0.5f)
                curveTo(5.55f, 14f, 5f, 13.43f, 5f, 12.74f)
                verticalLineToRelative(-9.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF43E5CA), 1f to Color(0xFF2764E7), start = Offset(4.47f, 3.99f), end = Offset(5.64f, 17.42f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.97f, 4.78f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.57f, -0.72f)
                lineToRelative(-0.58f, 0.2f)
                curveToRelative(-0.67f, 0.24f, -1.01f, 1f, -0.75f, 1.65f)
                lineToRelative(2.94f, 7.3f)
                curveToRelative(0.25f, 0.63f, 0.94f, 0.94f, 1.57f, 0.72f)
                lineToRelative(0.58f, -0.2f)
                curveToRelative(0.68f, -0.24f, 1.02f, -0.99f, 0.75f, -1.65f)
                lineToRelative(-2.94f, -7.3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF6CE0FF), start = Offset(5f, 0.18f), end = Offset(8.89f, 1.06f), tileMode = TileMode.Clamp),
            ) {
                moveTo(1f, 4f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineTo(1f)
                verticalLineTo(4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF6CE0FF), start = Offset(5f, 0.18f), end = Offset(8.89f, 1.06f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.31f, 5.62f)
                lineTo(9.42f, 6.79f)
                lineToRelative(0.75f, 1.84f)
                lineToRelative(2.88f, -1.16f)
                lineToRelative(-0.74f, -1.85f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9FF0F9), 1f to Color(0xFF6CE0FF), start = Offset(5f, 0.18f), end = Offset(8.89f, 1.06f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 4f)
                horizontalLineTo(5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _Library16!!
    }

@Suppress("ObjectPropertyName")
private var _Library16: ImageVector? = null
