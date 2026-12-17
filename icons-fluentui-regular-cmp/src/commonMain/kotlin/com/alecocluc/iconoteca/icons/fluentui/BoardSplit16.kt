package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BoardSplit16: ImageVector
    get() {
        if (_BoardSplit16 != null) {
            return _BoardSplit16!!
        }
        _BoardSplit16 = ImageVector.Builder(
            name = "BoardSplit16",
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
                moveTo(4.5f, 3f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(6f)
                verticalLineTo(3f)
                horizontalLineTo(4.5f)
                close()
                moveTo(3f, 8f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(9f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                close()
                moveToRelative(7f, 1f)
                horizontalLineToRelative(3f)
                verticalLineTo(7f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(3f, 1f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(10f)
                close()
                moveToRelative(0f, -5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineTo(4.5f)
                close()
            }
        }.build()
        return _BoardSplit16!!
    }

@Suppress("ObjectPropertyName")
private var _BoardSplit16: ImageVector? = null
