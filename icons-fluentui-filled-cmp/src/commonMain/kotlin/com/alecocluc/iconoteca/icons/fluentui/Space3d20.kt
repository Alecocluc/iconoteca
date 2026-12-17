package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Space3d20: ImageVector
    get() {
        if (_Space3d20 != null) {
            return _Space3d20!!
        }
        _Space3d20 = ImageVector.Builder(
            name = "Space3d20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(6.5f)
                horizontalLineToRelative(-0.71f)
                lineTo(14.86f, 10f)
                horizontalLineTo(16f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1.14f)
                lineTo(3.7f, 12.5f)
                horizontalLineTo(3f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, 8f)
                verticalLineToRelative(-0.5f)
                horizontalLineToRelative(4.34f)
                lineToRelative(-0.82f, 2.86f)
                lineToRelative(-0.2f, 0.64f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                close()
                moveToRelative(4.48f, 2.64f)
                lineToRelative(0.9f, -3.14f)
                horizontalLineToRelative(3.24f)
                lineToRelative(0.9f, 3.13f)
                lineToRelative(0.1f, 0.37f)
                horizontalLineTo(7.37f)
                lineToRelative(0.1f, -0.36f)
                horizontalLineToRelative(0.01f)
                close()
                moveToRelative(1.18f, -4.14f)
                horizontalLineToRelative(2.68f)
                lineToRelative(-0.72f, -2.5f)
                horizontalLineTo(9.38f)
                lineToRelative(-0.72f, 2.5f)
                close()
                moveToRelative(4.82f, 3.86f)
                lineToRelative(-0.82f, -2.86f)
                horizontalLineTo(17f)
                verticalLineToRelative(0.5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-0.35f)
                lineToRelative(-0.17f, -0.63f)
                close()
                moveToRelative(-1.1f, -3.86f)
                horizontalLineToRelative(2.76f)
                lineTo(13.7f, 10f)
                horizontalLineToRelative(-2.05f)
                lineToRelative(0.72f, 2.5f)
                close()
                moveToRelative(-7.52f, 0f)
                horizontalLineToRelative(2.76f)
                lineToRelative(0.72f, -2.5f)
                horizontalLineTo(6.29f)
                lineToRelative(-1.43f, 2.5f)
                close()
            }
        }.build()
        return _Space3d20!!
    }

@Suppress("ObjectPropertyName")
private var _Space3d20: ImageVector? = null
