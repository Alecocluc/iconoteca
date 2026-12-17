package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDensity28: ImageVector
    get() {
        if (_TextDensity28 != null) {
            return _TextDensity28!!
        }
        _TextDensity28 = ImageVector.Builder(
            name = "TextDensity28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.25f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(12f, 5f)
                horizontalLineTo(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8f)
                verticalLineTo(5f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineTo(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8f)
                verticalLineTo(9f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineTo(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8f)
                verticalLineTo(13f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineTo(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8f)
                verticalLineTo(17f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineTo(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8f)
                verticalLineTo(21f)
                close()
                moveToRelative(10.5f, 0f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                verticalLineTo(16f)
                horizontalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
                moveToRelative(0f, -9f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                verticalLineTo(7f)
                horizontalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _TextDensity28!!
    }

@Suppress("ObjectPropertyName")
private var _TextDensity28: ImageVector? = null
