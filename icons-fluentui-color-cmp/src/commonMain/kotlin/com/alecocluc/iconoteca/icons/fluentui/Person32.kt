package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Person32: ImageVector
    get() {
        if (_Person32 != null) {
            return _Person32!!
        }
        _Person32 = ImageVector.Builder(
            name = "Person32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF212121)),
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
                fill = SolidColor(Color(0xFF242424)),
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
        }.build()
        return _Person32!!
    }

@Suppress("ObjectPropertyName")
private var _Person32: ImageVector? = null
