package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonAdd32: ImageVector
    get() {
        if (_PersonAdd32 != null) {
            return _PersonAdd32!!
        }
        _PersonAdd32 = ImageVector.Builder(
            name = "PersonAdd32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(9.71f, 19.6f), end = Offset(13.58f, 31.98f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.5f, 18f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 16f, 30f)
                curveToRelative(3.2f, 0f, 6.14f, -0.82f, 8.32f, -2.2f)
                curveTo(26.48f, 26.41f, 28f, 24.4f, 28f, 22f)
                verticalLineToRelative(-0.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, -3.5f)
                horizontalLineToRelative(-17f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(16f, 16.57f), end = Offset(21.43f, 36.86f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.5f, 18f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 16f, 30f)
                curveToRelative(3.2f, 0f, 6.14f, -0.82f, 8.32f, -2.2f)
                curveTo(26.48f, 26.41f, 28f, 24.4f, 28f, 22f)
                verticalLineToRelative(-0.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, -3.5f)
                horizontalLineToRelative(-17f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.49f to Color(0xFF30116E), 0.91f to Color(0x0030116E), center = Offset(24f, 23f), radius = 15f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(7.5f, 18f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 16f, 30f)
                curveToRelative(3.2f, 0f, 6.14f, -0.82f, 8.32f, -2.2f)
                curveTo(26.48f, 26.41f, 28f, 24.4f, 28f, 22f)
                verticalLineToRelative(-0.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, -3.5f)
                horizontalLineToRelative(-17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF212121)),
            ) {
                moveTo(16f, 16f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(12.33f, 3.86f), end = Offset(19.46f, 15.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 16f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(16.54f, 18.81f), end = Offset(26.89f, 29.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(31f, 23.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFFFFFFFF)),
            ) {
                moveTo(23.75f, 18f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(3.75f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(24.5f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(24f)
                horizontalLineToRelative(-3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(23f)
                verticalLineToRelative(-3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _PersonAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAdd32: ImageVector? = null
