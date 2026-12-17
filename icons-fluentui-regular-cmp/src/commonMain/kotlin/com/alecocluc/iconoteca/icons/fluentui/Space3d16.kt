package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Space3d16: ImageVector
    get() {
        if (_Space3d16 != null) {
            return _Space3d16!!
        }
        _Space3d16 = ImageVector.Builder(
            name = "Space3d16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(3f, 11f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(0.14f)
                lineToRelative(0.67f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(2.64f, -1f)
                lineToRelative(0.67f, -2f)
                horizontalLineTo(5.27f)
                lineToRelative(-1.34f, 2f)
                horizontalLineToRelative(1.71f)
                close()
                moveToRelative(0.72f, 1f)
                lineToRelative(-0.67f, 2f)
                horizontalLineToRelative(4.62f)
                lineToRelative(-0.67f, -2f)
                horizontalLineTo(6.36f)
                close()
                moveToRelative(2.95f, -1f)
                lineToRelative(-0.67f, -2f)
                horizontalLineTo(7.36f)
                lineToRelative(-0.67f, 2f)
                horizontalLineToRelative(2.62f)
                close()
                moveToRelative(1.38f, 1f)
                lineToRelative(0.67f, 2f)
                horizontalLineToRelative(0.14f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(-2.3f)
                close()
                moveToRelative(1.38f, -1f)
                lineToRelative(-1.34f, -2f)
                horizontalLineTo(9.7f)
                lineToRelative(0.67f, 2f)
                horizontalLineToRelative(1.7f)
                close()
                moveTo(13f, 4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(10f)
                verticalLineTo(4.5f)
                close()
                moveTo(3f, 9.6f)
                lineTo(4.07f, 8f)
                horizontalLineTo(3f)
                verticalLineToRelative(1.6f)
                close()
                moveToRelative(10f, 0f)
                verticalLineTo(8f)
                horizontalLineToRelative(-1.07f)
                lineTo(13f, 9.6f)
                close()
            }
        }.build()
        return _Space3d16!!
    }

@Suppress("ObjectPropertyName")
private var _Space3d16: ImageVector? = null
