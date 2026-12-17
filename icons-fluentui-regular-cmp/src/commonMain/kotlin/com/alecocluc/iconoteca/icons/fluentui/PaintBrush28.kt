package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PaintBrush28: ImageVector
    get() {
        if (_PaintBrush28 != null) {
            return _PaintBrush28!!
        }
        _PaintBrush28 = ImageVector.Builder(
            name = "PaintBrush28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(13.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 8.75f, 19f)
                horizontalLineTo(11f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, false, 6f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(2.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22f, 16.25f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(6.75f)
                close()
                moveTo(20.5f, 3.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(-13f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3.5f)
                horizontalLineToRelative(1.5f)
                close()
                moveToRelative(-13f, 11f)
                horizontalLineToRelative(13f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(23f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(14.5f)
                close()
            }
        }.build()
        return _PaintBrush28!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush28: ImageVector? = null
