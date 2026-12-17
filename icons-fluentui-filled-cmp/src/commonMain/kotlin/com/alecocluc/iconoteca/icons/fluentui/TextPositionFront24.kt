package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPositionFront24: ImageVector
    get() {
        if (_TextPositionFront24 != null) {
            return _TextPositionFront24!!
        }
        _TextPositionFront24 = ImageVector.Builder(
            name = "TextPositionFront24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 3.75f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(16.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3.75f)
                close()
                moveToRelative(8.25f, 5f)
                curveToRelative(-0.78f, 0f, -1.47f, 0.4f, -1.87f, 1f)
                horizontalLineToRelative(-2.2f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 8.13f, 0f)
                horizontalLineToRelative(-2.19f)
                curveToRelative(-0.4f, -0.6f, -1.09f, -1f, -1.87f, -1f)
                close()
                moveToRelative(-8.25f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(16.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(3.75f)
                close()
                moveToRelative(4f, 3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(8.5f, 0f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(-13.5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(16.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3.75f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _TextPositionFront24!!
    }

@Suppress("ObjectPropertyName")
private var _TextPositionFront24: ImageVector? = null
