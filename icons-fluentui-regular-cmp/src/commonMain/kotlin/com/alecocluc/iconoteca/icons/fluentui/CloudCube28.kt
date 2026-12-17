package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudCube28: ImageVector
    get() {
        if (_CloudCube28 != null) {
            return _CloudCube28!!
        }
        _CloudCube28 = ImageVector.Builder(
            name = "CloudCube28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 5.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -5.5f, 5.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.72f)
                horizontalLineTo(7.5f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(13f)
                verticalLineTo(21f)
                horizontalLineTo(7.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.43f, -10.98f)
                arcToRelative(7f, 7f, 0f, false, true, 13.86f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 5f, 4.6f)
                arcToRelative(3f, 3f, 0f, false, false, -0.63f, -0.4f)
                lineToRelative(-1.28f, -0.62f)
                arcToRelative(4f, 4f, 0f, false, false, -3.52f, -2.1f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.72f)
                arcTo(5.5f, 5.5f, 0f, false, false, 14f, 5.5f)
                close()
                moveToRelative(12f, 16.58f)
                verticalLineToRelative(-5.16f)
                arcToRelative(2f, 2f, 0f, false, false, -1.13f, -1.8f)
                lineToRelative(-4f, -1.92f)
                arcToRelative(2f, 2f, 0f, false, false, -1.74f, 0f)
                lineToRelative(-4f, 1.92f)
                arcToRelative(2f, 2f, 0f, false, false, -1.13f, 1.8f)
                verticalLineToRelative(5.16f)
                arcToRelative(2f, 2f, 0f, false, false, 1.13f, 1.8f)
                lineToRelative(4f, 1.92f)
                arcToRelative(2f, 2f, 0f, false, false, 1.74f, 0f)
                lineToRelative(4f, -1.92f)
                arcToRelative(2f, 2f, 0f, false, false, 1.13f, -1.8f)
                close()
                moveToRelative(-9.95f, -5.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.67f, -0.23f)
                lineTo(20f, 18.13f)
                lineToRelative(3.28f, -1.58f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.44f, 0.9f)
                lineTo(20.5f, 19f)
                verticalLineTo(23f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-4f)
                lineToRelative(-3.22f, -1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.23f, -0.67f)
                close()
            }
        }.build()
        return _CloudCube28!!
    }

@Suppress("ObjectPropertyName")
private var _CloudCube28: ImageVector? = null
