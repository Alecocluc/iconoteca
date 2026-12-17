package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ResizeVideo20: ImageVector
    get() {
        if (_ResizeVideo20 != null) {
            return _ResizeVideo20!!
        }
        _ResizeVideo20 = ImageVector.Builder(
            name = "ResizeVideo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 2f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(6.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(6.5f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(15f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-3.5f)
                close()
                moveTo(3.5f, 10f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 12.5f)
                verticalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 19f)
                horizontalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 10f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(0.72f, 2.55f)
                lineToRelative(3f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.9f)
                lineToRelative(-3f, 1.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3.5f, 16f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.72f, -0.45f)
                close()
            }
        }.build()
        return _ResizeVideo20!!
    }

@Suppress("ObjectPropertyName")
private var _ResizeVideo20: ImageVector? = null
