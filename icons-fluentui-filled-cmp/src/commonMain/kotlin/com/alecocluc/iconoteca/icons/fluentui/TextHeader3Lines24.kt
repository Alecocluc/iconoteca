package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader3Lines24: ImageVector
    get() {
        if (_TextHeader3Lines24 != null) {
            return _TextHeader3Lines24!!
        }
        _TextHeader3Lines24 = ImageVector.Builder(
            name = "TextHeader3Lines24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.57f, 3.81f)
                arcToRelative(1.92f, 1.92f, 0f, false, false, -1.83f, 0.53f)
                arcToRelative(1f, 1f, 0f, true, true, -1.48f, -1.33f)
                arcToRelative(3.9f, 3.9f, 0f, false, true, 3.92f, -1.1f)
                curveToRelative(1.68f, 0.53f, 2.74f, 2.51f, 1.6f, 4.22f)
                curveToRelative(-0.1f, 0.14f, -0.2f, 0.26f, -0.3f, 0.37f)
                lineToRelative(0.3f, 0.37f)
                curveToRelative(1.14f, 1.71f, 0.08f, 3.7f, -1.6f, 4.23f)
                arcToRelative(3.9f, 3.9f, 0f, false, true, -3.92f, -1.1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.48f, -1.34f)
                curveToRelative(0.47f, 0.52f, 1.31f, 0.7f, 1.83f, 0.53f)
                curveToRelative(0.32f, -0.1f, 0.53f, -0.31f, 0.62f, -0.53f)
                arcToRelative(0.68f, 0.68f, 0f, false, false, -0.08f, -0.67f)
                curveToRelative(-0.28f, -0.42f, -0.74f, -0.48f, -1.46f, -0.49f)
                horizontalLineToRelative(-0.14f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(0.14f)
                curveToRelative(0.72f, 0f, 1.18f, -0.07f, 1.46f, -0.49f)
                arcToRelative(0.68f, 0.68f, 0f, false, false, 0.08f, -0.66f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, -0.62f, -0.54f)
                close()
                moveTo(4f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(3f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(4f)
                verticalLineTo(3f)
                close()
                moveTo(3f, 19f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(-1f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _TextHeader3Lines24!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader3Lines24: ImageVector? = null
