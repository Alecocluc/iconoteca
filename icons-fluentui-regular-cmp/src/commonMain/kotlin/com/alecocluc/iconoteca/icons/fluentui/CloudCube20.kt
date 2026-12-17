package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudCube20: ImageVector
    get() {
        if (_CloudCube20 != null) {
            return _CloudCube20!!
        }
        _CloudCube20 = ImageVector.Builder(
            name = "CloudCube20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                curveToRelative(2.73f, 0f, 4.32f, 1.8f, 4.62f, 4.04f)
                arcToRelative(2f, 2f, 0f, false, false, -0.51f, 0.17f)
                lineToRelative(-0.45f, 0.22f)
                verticalLineToRelative(-0.08f)
                curveTo(13.44f, 6.32f, 12.1f, 5f, 10f, 5f)
                curveTo(7.89f, 5f, 6.55f, 6.32f, 6.35f, 8.35f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 0.9f)
                horizontalLineToRelative(-0.07f)
                arcTo(2.33f, 2.33f, 0f, false, false, 3f, 11.62f)
                arcTo(2.33f, 2.33f, 0f, false, false, 5.28f, 14f)
                horizontalLineTo(10f)
                verticalLineToRelative(1f)
                horizontalLineTo(5.28f)
                arcTo(3.33f, 3.33f, 0f, false, true, 2f, 11.62f)
                curveToRelative(0f, -1.8f, 1.37f, -3.27f, 3.1f, -3.37f)
                horizontalLineToRelative(0.25f)
                curveTo(5.6f, 5.9f, 7.18f, 4f, 10f, 4f)
                close()
                moveToRelative(8.45f, 6.6f)
                lineToRelative(-3f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, 0f)
                lineToRelative(-3f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, 0.9f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 0.55f, 0.9f)
                lineToRelative(3f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, 0f)
                lineToRelative(3f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.55f, -0.9f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, -0.9f)
                close()
                moveToRelative(-6.41f, 1.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, -0.26f)
                lineToRelative(2.3f, 0.99f)
                lineToRelative(2.3f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.93f)
                lineToRelative(-2.2f, 0.94f)
                verticalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-2.67f)
                lineToRelative(-2.2f, -0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.26f, -0.66f)
                close()
            }
        }.build()
        return _CloudCube20!!
    }

@Suppress("ObjectPropertyName")
private var _CloudCube20: ImageVector? = null
