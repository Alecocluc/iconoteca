package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodeFsRectangle16: ImageVector
    get() {
        if (_CodeFsRectangle16 != null) {
            return _CodeFsRectangle16!!
        }
        _CodeFsRectangle16 = ImageVector.Builder(
            name = "CodeFsRectangle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 9f)
                horizontalLineToRelative(1f)
                verticalLineTo(8f)
                horizontalLineTo(9f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(3.25f, -6f)
                horizontalLineToRelative(-9.5f)
                curveTo(1.78f, 3f, 1f, 3.79f, 1f, 4.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.96f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.96f, 0f, 1.75f, -0.79f, 1.75f, -1.75f)
                verticalLineToRelative(-7.5f)
                curveTo(14f, 3.79f, 13.21f, 3f, 12.25f, 3f)
                close()
                moveTo(5.96f, 6.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.46f, 0.3f)
                horizontalLineTo(4f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(4f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.11f, 0.54f)
                close()
                moveTo(11.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(9f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                close()
            }
        }.build()
        return _CodeFsRectangle16!!
    }

@Suppress("ObjectPropertyName")
private var _CodeFsRectangle16: ImageVector? = null
