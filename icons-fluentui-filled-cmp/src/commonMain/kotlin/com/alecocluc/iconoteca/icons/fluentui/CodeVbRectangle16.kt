package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodeVbRectangle16: ImageVector
    get() {
        if (_CodeVbRectangle16 != null) {
            return _CodeVbRectangle16!!
        }
        _CodeVbRectangle16 = ImageVector.Builder(
            name = "CodeVbRectangle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 3f)
                horizontalLineToRelative(-9.5f)
                curveTo(1.78f, 3f, 1f, 3.79f, 1f, 4.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.96f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.96f, 0f, 1.75f, -0.79f, 1.75f, -1.75f)
                verticalLineToRelative(-7.5f)
                curveTo(14f, 3.79f, 13.21f, 3f, 12.25f, 3f)
                close()
                moveTo(7.47f, 6.68f)
                lineToRelative(-1.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, 0.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, -0.32f)
                lineToRelative(-1.5f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.01f, -0.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.93f, 0.03f)
                lineTo(5.5f, 9.08f)
                lineToRelative(1.03f, -2.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.65f, -0.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.29f, 0.65f)
                close()
                moveToRelative(3.69f, 3.34f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.41f, 0.98f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.23f, 2.36f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.42f, 1.66f)
                close()
                moveTo(9.75f, 9f)
                horizontalLineTo(9f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                close()
                moveToRelative(0.1f, -1.15f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9.5f, 7f)
                horizontalLineTo(9f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                close()
            }
        }.build()
        return _CodeVbRectangle16!!
    }

@Suppress("ObjectPropertyName")
private var _CodeVbRectangle16: ImageVector? = null
