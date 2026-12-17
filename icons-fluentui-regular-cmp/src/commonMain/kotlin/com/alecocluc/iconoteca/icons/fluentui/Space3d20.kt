package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Space3d20: ImageVector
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
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(13f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(12f)
                verticalLineTo(6f)
                close()
                moveTo(4f, 12f)
                lineToRelative(1.14f, -2f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0.86f, 0.5f)
                horizontalLineToRelative(2.76f)
                lineToRelative(0.72f, -2.5f)
                horizontalLineTo(6.29f)
                lineToRelative(-1.43f, 2.5f)
                close()
                moveToRelative(-0.86f, 1f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(0.62f)
                lineToRelative(0.72f, -2.5f)
                horizontalLineTo(4f)
                close()
                moveToRelative(4.38f, 0f)
                lineTo(7.66f, 16f)
                horizontalLineToRelative(4.68f)
                lineToRelative(-0.72f, -2.5f)
                horizontalLineTo(8.38f)
                close()
                moveToRelative(4.28f, 0f)
                lineToRelative(0.72f, 2.5f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-0.5f)
                horizontalLineToRelative(-3.34f)
                close()
                moveToRelative(2.48f, -1f)
                lineTo(13.7f, 10f)
                horizontalLineToRelative(-2.05f)
                lineToRelative(0.72f, 2.5f)
                horizontalLineToRelative(2.76f)
                close()
                moveToRelative(-3.8f, 0f)
                lineToRelative(-0.72f, -2.5f)
                horizontalLineTo(9.38f)
                lineToRelative(-0.72f, 2.5f)
                horizontalLineToRelative(2.68f)
                close()
                moveTo(16f, 12f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-1.14f)
                lineTo(16f, 12f)
                close()
            }
        }.build()
        return _Space3d20!!
    }

@Suppress("ObjectPropertyName")
private var _Space3d20: ImageVector? = null
