package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CodeVbRectangle16: ImageVector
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
                moveTo(10.73f, 8.36f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9.5f, 6f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.5f)
                horizontalLineToRelative(1.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.98f, -2.64f)
                close()
                moveTo(9f, 7f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(9f)
                verticalLineTo(7f)
                close()
                moveToRelative(0.75f, 3f)
                horizontalLineTo(9f)
                verticalLineTo(9f)
                horizontalLineToRelative(0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
                moveTo(7.47f, 6.68f)
                lineToRelative(-1.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, 0f)
                lineToRelative(-1.5f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.94f, -0.36f)
                lineTo(5.5f, 9.08f)
                lineToRelative(1.03f, -2.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.94f, 0.36f)
                close()
                moveTo(2.75f, 3f)
                curveTo(1.78f, 3f, 1f, 3.78f, 1f, 4.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-7.5f)
                curveTo(14f, 3.78f, 13.22f, 3f, 12.25f, 3f)
                horizontalLineToRelative(-9.5f)
                close()
                moveTo(2f, 4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _CodeVbRectangle16!!
    }

@Suppress("ObjectPropertyName")
private var _CodeVbRectangle16: ImageVector? = null
