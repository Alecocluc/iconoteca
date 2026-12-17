package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Space3d16: ImageVector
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
                verticalLineTo(10f)
                horizontalLineToRelative(-0.73f)
                lineToRelative(-1.34f, -2f)
                horizontalLineTo(13f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.07f)
                lineToRelative(-1.34f, 2f)
                horizontalLineTo(2f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(0f, 7f)
                verticalLineTo(11f)
                horizontalLineToRelative(3.3f)
                lineToRelative(-1f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                close()
                moveToRelative(4.36f, -0.5f)
                horizontalLineToRelative(3.28f)
                lineToRelative(1f, 3f)
                horizontalLineTo(5.36f)
                lineToRelative(1f, -3f)
                close()
                moveToRelative(0.33f, -1f)
                horizontalLineToRelative(2.62f)
                lineToRelative(-0.67f, -2f)
                horizontalLineTo(7.36f)
                lineToRelative(-0.67f, 2f)
                close()
                moveToRelative(4f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.3f, 2.5f)
                lineToRelative(-1f, -3f)
                close()
                moveToRelative(-0.33f, -1f)
                horizontalLineToRelative(1.7f)
                lineToRelative(-1.33f, -2f)
                horizontalLineTo(9.7f)
                lineToRelative(0.67f, 2f)
                close()
                moveToRelative(-6.43f, 0f)
                horizontalLineToRelative(1.71f)
                lineToRelative(0.67f, -2f)
                horizontalLineTo(5.27f)
                lineToRelative(-1.34f, 2f)
                close()
            }
        }.build()
        return _Space3d16!!
    }

@Suppress("ObjectPropertyName")
private var _Space3d16: ImageVector? = null
