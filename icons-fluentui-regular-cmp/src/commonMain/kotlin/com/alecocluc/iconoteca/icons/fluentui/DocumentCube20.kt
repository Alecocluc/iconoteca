package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentCube20: ImageVector
    get() {
        if (_DocumentCube20 != null) {
            return _DocumentCube20!!
        }
        _DocumentCube20 = ImageVector.Builder(
            name = "DocumentCube20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5.26f)
                lineToRelative(0.1f, -0.05f)
                arcTo(2f, 2f, 0f, false, true, 5f, 9f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(9.94f)
                arcToRelative(2f, 2f, 0f, false, true, -0.61f, 1f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(7.41f)
                curveToRelative(0f, -0.4f, -0.16f, -0.78f, -0.44f, -1.06f)
                lineToRelative(-3.91f, -3.91f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10.59f, 2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(8.8f, 5f)
                horizontalLineToRelative(-3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(3.2f)
                lineTo(14.8f, 7f)
                close()
                moveToRelative(-9.35f, 3.1f)
                lineToRelative(3f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.55f, 0.9f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -0.55f, 0.9f)
                lineToRelative(-3f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, 0f)
                lineToRelative(-3f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.55f, -0.9f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 0.55f, -0.9f)
                lineToRelative(3f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, 0f)
                close()
                moveTo(2.7f, 12.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.92f)
                lineToRelative(2.2f, 0.94f)
                verticalLineTo(17f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-2.67f)
                lineToRelative(2.2f, -0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.92f)
                lineToRelative(-2.3f, 0.99f)
                lineToRelative(-2.3f, -1f)
                close()
            }
        }.build()
        return _DocumentCube20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentCube20: ImageVector? = null
