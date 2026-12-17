package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SplitVertical28: ImageVector
    get() {
        if (_SplitVertical28 != null) {
            return _SplitVertical28!!
        }
        _SplitVertical28 = ImageVector.Builder(
            name = "SplitVertical28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 25.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(22.5f)
                close()
                moveTo(4.75f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 24f)
                horizontalLineTo(12f)
                verticalLineToRelative(-1.5f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineTo(12f)
                verticalLineTo(4f)
                horizontalLineTo(4.75f)
                close()
                moveToRelative(18f, 18.5f)
                horizontalLineTo(15.5f)
                verticalLineTo(24f)
                horizontalLineToRelative(7.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, -2.75f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22.75f, 4f)
                horizontalLineTo(15.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(7.25f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                close()
            }
        }.build()
        return _SplitVertical28!!
    }

@Suppress("ObjectPropertyName")
private var _SplitVertical28: ImageVector? = null
