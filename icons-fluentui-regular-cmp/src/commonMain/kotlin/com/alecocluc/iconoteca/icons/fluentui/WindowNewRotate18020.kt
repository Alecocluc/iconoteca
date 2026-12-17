package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowNewRotate18020: ImageVector
    get() {
        if (_WindowNewRotate18020 != null) {
            return _WindowNewRotate18020!!
        }
        _WindowNewRotate18020 = ImageVector.Builder(
            name = "WindowNewRotate18020",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 17f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, 2.13f, -2.87f)
                arcTo(3f, 3f, 0f, false, true, 8f, 3f)
                horizontalLineToRelative(4.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 17f, 7.5f)
                verticalLineTo(12f)
                arcToRelative(3f, 3f, 0f, false, true, -2.13f, 2.87f)
                arcTo(3f, 3f, 0f, false, true, 12f, 17f)
                horizontalLineTo(6f)
                close()
                moveToRelative(9f, -3.27f)
                arcTo(2f, 2f, 0f, false, false, 16f, 12f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 12.5f, 4f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -1.73f, 1f)
                horizontalLineTo(12f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(5.73f)
                close()
                moveTo(12f, 16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-5.5f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2.8f)
                lineToRelative(4.15f, -4.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(7.71f, 13f)
                horizontalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _WindowNewRotate18020!!
    }

@Suppress("ObjectPropertyName")
private var _WindowNewRotate18020: ImageVector? = null
