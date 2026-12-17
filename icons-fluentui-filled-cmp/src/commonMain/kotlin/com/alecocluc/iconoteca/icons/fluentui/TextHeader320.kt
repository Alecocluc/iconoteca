package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader320: ImageVector
    get() {
        if (_TextHeader320 != null) {
            return _TextHeader320!!
        }
        _TextHeader320 = ImageVector.Builder(
            name = "TextHeader320",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.75f, 3.5f)
                curveToRelative(2.04f, 0f, 3.75f, 1.6f, 3.75f, 3.63f)
                curveToRelative(0f, 1.18f, -0.58f, 2.21f, -1.47f, 2.87f)
                curveToRelative(0.89f, 0.66f, 1.47f, 1.7f, 1.47f, 2.88f)
                curveToRelative(0f, 2.03f, -1.71f, 3.62f, -3.75f, 3.62f)
                curveToRelative(-1.61f, 0f, -3.2f, -1f, -3.71f, -2.51f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.42f, -0.48f)
                curveToRelative(0.27f, 0.81f, 1.23f, 1.49f, 2.29f, 1.49f)
                curveToRelative(1.27f, 0f, 2.25f, -0.98f, 2.25f, -2.13f)
                curveToRelative(0f, -1.14f, -0.98f, -2.12f, -2.25f, -2.12f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(1.27f, 0f, 2.25f, -0.98f, 2.25f, -2.13f)
                curveTo(17f, 5.99f, 16.02f, 5f, 14.75f, 5f)
                curveToRelative(-1.06f, 0f, -2.02f, 0.68f, -2.29f, 1.49f)
                arcTo(0.75f, 0.75f, 0f, false, true, 11.04f, 6f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, 3.71f, -2.51f)
                close()
                moveToRelative(-5.5f, 0.5f)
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
            }
        }.build()
        return _TextHeader320!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader320: ImageVector? = null
