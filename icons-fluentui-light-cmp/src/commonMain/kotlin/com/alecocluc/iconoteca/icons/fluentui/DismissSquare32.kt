package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.DismissSquare32: ImageVector
    get() {
        if (_DismissSquare32 != null) {
            return _DismissSquare32!!
        }
        _DismissSquare32 = ImageVector.Builder(
            name = "DismissSquare32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                close()
                moveToRelative(-17f, 1f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 28f)
                horizontalLineToRelative(17f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-17f)
                arcTo(3.5f, 3.5f, 0f, false, false, 24.5f, 4f)
                horizontalLineToRelative(-17f)
                close()
                moveToRelative(13.65f, 6.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(16.71f, 16f)
                lineToRelative(5.14f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(16f, 16.71f)
                lineToRelative(-5.15f, 5.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(15.29f, 16f)
                lineToRelative(-5.14f, -5.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(16f, 15.29f)
                lineToRelative(5.15f, -5.14f)
                close()
            }
        }.build()
        return _DismissSquare32!!
    }

@Suppress("ObjectPropertyName")
private var _DismissSquare32: ImageVector? = null
