package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonHeart28: ImageVector
    get() {
        if (_PersonHeart28 != null) {
            return _PersonHeart28!!
        }
        _PersonHeart28 = ImageVector.Builder(
            name = "PersonHeart28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(8.76f, 17.33f), end = Offset(11.99f, 27.65f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 19.71f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, false, -2.5f, -2.96f)
                lineTo(20f, 17.5f)
                lineTo(18.5f, 16f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.71f)
                curveTo(4f, 23.43f, 8.21f, 26f, 14f, 26f)
                reflectiveCurveToRelative(10f, -2.7f, 10f, -6.29f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(14f, 14.81f), end = Offset(18.52f, 31.71f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 19.71f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, false, -2.5f, -2.96f)
                lineTo(20f, 17.5f)
                lineTo(18.5f, 16f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.71f)
                curveTo(4f, 23.43f, 8.21f, 26f, 14f, 26f)
                reflectiveCurveToRelative(10f, -2.7f, 10f, -6.29f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.44f to Color(0xFF30116E), 0.72f to Color(0xCF30116E), 1f to Color(0x0030116E), center = Offset(19.5f, 23f), radius = 10f, tileMode = TileMode.Clamp),
                fillAlpha = 0.25f,
            ) {
                moveTo(24f, 19.71f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, false, -2.5f, -2.96f)
                lineTo(20f, 17.5f)
                lineTo(18.5f, 16f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.71f)
                curveTo(4f, 23.43f, 8.21f, 26f, 14f, 26f)
                reflectiveCurveToRelative(10f, -2.7f, 10f, -6.29f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(10.85f, 3.6f), end = Offset(16.97f, 13.36f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFC92CB), 1f to Color(0xFFD7257D), start = Offset(14.56f, 15.75f), end = Offset(22.21f, 28.88f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(25.96f, 21.3f)
                lineToRelative(-5.24f, 5.4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.44f, 0f)
                lineToRelative(-5.23f, -5.4f)
                arcToRelative(3.71f, 3.71f, 0f, true, true, 5.33f, -5.17f)
                lineToRelative(0.62f, 0.64f)
                lineToRelative(0.63f, -0.64f)
                arcToRelative(3.71f, 3.71f, 0f, true, true, 5.33f, 5.17f)
                close()
            }
        }.build()
        return _PersonHeart28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHeart28: ImageVector? = null
