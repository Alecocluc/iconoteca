package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ImageReflection32: ImageVector
    get() {
        if (_ImageReflection32 != null) {
            return _ImageReflection32!!
        }
        _ImageReflection32 = ImageVector.Builder(
            name = "ImageReflection32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(4f, 6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 8.5f, 2f)
                horizontalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 28f, 6.5f)
                verticalLineToRelative(14f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -2.44f, 4f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 2.44f, 4f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, -3.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                curveToRelative(0.74f, 0f, 1.43f, -0.23f, 2f, -0.62f)
                lineToRelative(-8.44f, -8.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineTo(6.5f, 23.38f)
                curveToRelative(0.57f, 0.39f, 1.26f, 0.62f, 2f, 0.62f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5f, 28.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 2.44f, -4f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -2.44f, -4f)
                verticalLineToRelative(-14f)
                close()
                moveToRelative(1.77f, 16.2f)
                lineToRelative(8.46f, -8.47f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 0f)
                lineToRelative(8.46f, 8.46f)
                curveToRelative(0.48f, -0.6f, 0.77f, -1.36f, 0.77f, -2.19f)
                verticalLineToRelative(-14f)
                arcTo(3.5f, 3.5f, 0f, false, false, 23.5f, 3f)
                horizontalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5f, 6.5f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 0.83f, 0.29f, 1.6f, 0.77f, 2.2f)
                close()
                moveTo(17.5f, 24f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _ImageReflection32!!
    }

@Suppress("ObjectPropertyName")
private var _ImageReflection32: ImageVector? = null
