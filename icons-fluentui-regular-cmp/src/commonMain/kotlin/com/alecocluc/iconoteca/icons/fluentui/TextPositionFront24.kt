package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextPositionFront24: ImageVector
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
                moveTo(3.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(3.75f)
                close()
                moveTo(12f, 8.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9.7f, 10f)
                horizontalLineTo(8.14f)
                arcToRelative(4f, 4f, 0f, false, true, 7.74f, 0f)
                horizontalLineTo(14.3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12f, 8.5f)
                close()
                moveToRelative(-4f, 5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(13.5f)
                close()
                moveToRelative(8f, 0f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(13.5f)
                close()
                moveToRelative(4.25f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(16.5f)
                close()
                moveTo(3f, 18.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _TextPositionFront24!!
    }

@Suppress("ObjectPropertyName")
private var _TextPositionFront24: ImageVector? = null
