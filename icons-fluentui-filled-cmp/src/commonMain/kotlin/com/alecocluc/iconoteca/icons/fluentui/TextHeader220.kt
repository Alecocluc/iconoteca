package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader220: ImageVector
    get() {
        if (_TextHeader220 != null) {
            return _TextHeader220!!
        }
        _TextHeader220 = ImageVector.Builder(
            name = "TextHeader220",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.25f, 4f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(10.5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(5.5f, -0.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                arcToRelative(3.8f, 3.8f, 0f, false, true, -1.14f, 2.6f)
                curveToRelative(-0.62f, 0.67f, -1.43f, 1.27f, -2.16f, 1.81f)
                curveToRelative(-0.76f, 0.57f, -1.44f, 1.1f, -1.94f, 1.7f)
                curveToRelative(-0.3f, 0.36f, -0.53f, 0.73f, -0.65f, 1.14f)
                horizontalLineToRelative(5.14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                curveToRelative(0f, -1.16f, 0.47f, -2.1f, 1.11f, -2.86f)
                curveToRelative(0.63f, -0.74f, 1.45f, -1.37f, 2.19f, -1.93f)
                curveToRelative(0.77f, -0.58f, 1.46f, -1.08f, 1.96f, -1.63f)
                curveToRelative(0.5f, -0.53f, 0.74f, -1.02f, 0.74f, -1.58f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -4.47f, -0.37f)
                lineToRelative(-0.02f, 0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.46f, -0.32f)
                lineToRelative(0.03f, -0.17f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.67f, -2.96f)
                close()
            }
        }.build()
        return _TextHeader220!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader220: ImageVector? = null
