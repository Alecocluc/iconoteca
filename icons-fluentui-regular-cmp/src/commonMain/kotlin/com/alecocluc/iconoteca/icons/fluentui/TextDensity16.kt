package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDensity16: ImageVector
    get() {
        if (_TextDensity16 != null) {
            return _TextDensity16!!
        }
        _TextDensity16 = ImageVector.Builder(
            name = "TextDensity16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(7f, 3f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(7f)
                verticalLineTo(3f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(7f)
                verticalLineTo(9f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(5.5f, 0f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(10f)
                verticalLineTo(9f)
                horizontalLineToRelative(2.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                close()
                moveToRelative(0f, -5f)
                horizontalLineTo(10f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(10f)
                verticalLineTo(4f)
                horizontalLineToRelative(2.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                close()
            }
        }.build()
        return _TextDensity16!!
    }

@Suppress("ObjectPropertyName")
private var _TextDensity16: ImageVector? = null
