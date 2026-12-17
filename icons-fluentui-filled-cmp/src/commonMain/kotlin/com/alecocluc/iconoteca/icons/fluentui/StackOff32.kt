package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StackOff32: ImageVector
    get() {
        if (_StackOff32 != null) {
            return _StackOff32!!
        }
        _StackOff32 = ImageVector.Builder(
            name = "StackOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(24.88f, 26.3f)
                lineToRelative(3.41f, 3.4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.4f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.4f)
                lineToRelative(0.9f, 0.9f)
                arcTo(3f, 3f, 0f, false, false, 2f, 7f)
                verticalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(13.59f)
                lineToRelative(1.8f, 1.8f)
                arcTo(5f, 5f, 0f, false, true, 19f, 22f)
                horizontalLineTo(6.17f)
                arcTo(3f, 3f, 0f, false, false, 9f, 24f)
                horizontalLineToRelative(10f)
                curveToRelative(1.05f, 0f, 2.05f, -0.23f, 2.94f, -0.65f)
                lineToRelative(1.48f, 1.49f)
                arcTo(8.96f, 8.96f, 0f, false, true, 19f, 26f)
                horizontalLineToRelative(-8.83f)
                arcTo(3f, 3f, 0f, false, false, 13f, 28f)
                horizontalLineToRelative(6f)
                curveToRelative(2.16f, 0f, 4.18f, -0.62f, 5.88f, -1.7f)
                close()
                moveToRelative(-1.66f, -6.62f)
                lineToRelative(1.44f, 1.44f)
                arcTo(6.97f, 6.97f, 0f, false, false, 26f, 17f)
                verticalLineToRelative(-6f)
                arcToRelative(3f, 3f, 0f, false, false, -2f, -2.83f)
                verticalLineTo(17f)
                curveToRelative(0f, 0.99f, -0.29f, 1.9f, -0.78f, 2.68f)
                close()
                moveToRelative(2.87f, 2.87f)
                lineToRelative(1.42f, 1.42f)
                curveTo(29.07f, 22.07f, 30f, 19.65f, 30f, 17f)
                verticalLineToRelative(-2f)
                arcToRelative(3f, 3f, 0f, false, false, -2f, -2.83f)
                verticalLineTo(17f)
                curveToRelative(0f, 2.1f, -0.72f, 4.02f, -1.91f, 5.55f)
                close()
                moveTo(7.54f, 4f)
                lineToRelative(14.2f, 14.21f)
                curveToRelative(0.17f, -0.37f, 0.26f, -0.78f, 0.26f, -1.21f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(7.54f)
                close()
            }
        }.build()
        return _StackOff32!!
    }

@Suppress("ObjectPropertyName")
private var _StackOff32: ImageVector? = null
