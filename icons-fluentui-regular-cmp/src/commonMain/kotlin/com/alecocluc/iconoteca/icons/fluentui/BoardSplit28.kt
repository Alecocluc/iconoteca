package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BoardSplit28: ImageVector
    get() {
        if (_BoardSplit28 != null) {
            return _BoardSplit28!!
        }
        _BoardSplit28 = ImageVector.Builder(
            name = "BoardSplit28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                close()
                moveToRelative(1.5f, 7.75f)
                verticalLineToRelative(6.75f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(16f)
                verticalLineToRelative(-9f)
                horizontalLineTo(4.5f)
                close()
                moveTo(16f, 13f)
                verticalLineTo(4.5f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineTo(13f)
                horizontalLineTo(16f)
                close()
                moveToRelative(5.25f, 10.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(18f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(5.5f)
                horizontalLineToRelative(3.75f)
                close()
                moveToRelative(2.25f, -7f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-6f, -12f)
                verticalLineTo(10f)
                horizontalLineToRelative(6f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(17.5f)
                close()
            }
        }.build()
        return _BoardSplit28!!
    }

@Suppress("ObjectPropertyName")
private var _BoardSplit28: ImageVector? = null
