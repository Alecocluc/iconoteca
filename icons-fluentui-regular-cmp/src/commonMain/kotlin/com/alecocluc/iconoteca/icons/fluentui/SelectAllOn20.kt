package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SelectAllOn20: ImageVector
    get() {
        if (_SelectAllOn20 != null) {
            return _SelectAllOn20!!
        }
        _SelectAllOn20 = ImageVector.Builder(
            name = "SelectAllOn20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.33f, 6.62f)
                curveToRelative(0.2f, 0.19f, 0.23f, 0.5f, 0.05f, 0.7f)
                lineToRelative(-3.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.73f, 0.03f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(1.63f, 1.62f)
                lineToRelative(3.14f, -3.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.05f)
                close()
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(-0.25f, 12f)
                arcTo(3f, 3f, 0f, false, false, 8f, 17f)
                horizontalLineToRelative(4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -1f, -2.23f)
                verticalLineToRelative(6.73f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineTo(5.75f)
                close()
            }
        }.build()
        return _SelectAllOn20!!
    }

@Suppress("ObjectPropertyName")
private var _SelectAllOn20: ImageVector? = null
