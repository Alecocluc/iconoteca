package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Headset16: ImageVector
    get() {
        if (_Headset16 != null) {
            return _Headset16!!
        }
        _Headset16 = ImageVector.Builder(
            name = "Headset16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.03f)
                arcTo(5.01f, 5.01f, 0f, false, true, 8f, 1f)
                curveToRelative(2.76f, 0f, 5f, 2.25f, 5f, 5.03f)
                verticalLineToRelative(3.59f)
                curveToRelative(0f, 0.79f, -0.64f, 1.43f, -1.43f, 1.43f)
                horizontalLineToRelative(-1.43f)
                arcToRelative(0.72f, 0.72f, 0f, false, true, -0.71f, -0.72f)
                verticalLineTo(7.46f)
                curveToRelative(0f, -0.4f, 0.32f, -0.72f, 0.71f, -0.72f)
                horizontalLineToRelative(1.79f)
                verticalLineToRelative(-0.71f)
                arcTo(3.94f, 3.94f, 0f, false, false, 8f, 2.08f)
                arcToRelative(3.94f, 3.94f, 0f, false, false, -3.93f, 3.95f)
                verticalLineToRelative(0.71f)
                horizontalLineToRelative(1.79f)
                curveToRelative(0.4f, 0f, 0.71f, 0.33f, 0.71f, 0.72f)
                verticalLineToRelative(2.87f)
                curveToRelative(0f, 0.4f, -0.32f, 0.72f, -0.71f, 0.72f)
                horizontalLineTo(4.43f)
                curveToRelative(-0.12f, 0f, -0.24f, -0.01f, -0.36f, -0.04f)
                verticalLineToRelative(0.22f)
                curveToRelative(0f, 0.86f, 0.66f, 1.56f, 1.5f, 1.61f)
                horizontalLineToRelative(0.91f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, 3.13f, 0.54f)
                arcToRelative(1.61f, 1.61f, 0f, false, true, -3.13f, 0.54f)
                horizontalLineToRelative(-0.8f)
                arcTo(2.68f, 2.68f, 0f, false, true, 3f, 11.37f)
                verticalLineTo(6.03f)
                close()
            }
        }.build()
        return _Headset16!!
    }

@Suppress("ObjectPropertyName")
private var _Headset16: ImageVector? = null
