package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SquareMultiple48: ImageVector
    get() {
        if (_SquareMultiple48 != null) {
            return _SquareMultiple48!!
        }
        _SquareMultiple48 = ImageVector.Builder(
            name = "SquareMultiple48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 10f)
                horizontalLineTo(14f)
                curveToRelative(0.13f, -3.34f, 2.87f, -6f, 6.24f, -6f)
                horizontalLineToRelative(14.5f)
                curveToRelative(5.1f, 0f, 9.25f, 4.14f, 9.25f, 9.25f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 3.36f, -2.66f, 6.1f, -5.99f, 6.24f)
                verticalLineToRelative(-2.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.49f, -3.74f)
                verticalLineToRelative(-14.5f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, -6.75f, -6.75f)
                horizontalLineToRelative(-14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 16.5f, 10f)
                close()
                moveToRelative(-6.25f, 2f)
                arcTo(6.25f, 6.25f, 0f, false, false, 4f, 18.25f)
                verticalLineToRelative(19.5f)
                curveTo(4f, 41.2f, 6.8f, 44f, 10.25f, 44f)
                horizontalLineToRelative(19.5f)
                curveTo(33.2f, 44f, 36f, 41.2f, 36f, 37.75f)
                verticalLineToRelative(-19.5f)
                curveTo(36f, 14.8f, 33.2f, 12f, 29.75f, 12f)
                horizontalLineToRelative(-19.5f)
                close()
                moveTo(6.5f, 18.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-19.5f)
                close()
            }
        }.build()
        return _SquareMultiple48!!
    }

@Suppress("ObjectPropertyName")
private var _SquareMultiple48: ImageVector? = null
