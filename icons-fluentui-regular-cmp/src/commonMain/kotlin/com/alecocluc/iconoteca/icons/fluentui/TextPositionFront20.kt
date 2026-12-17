package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextPositionFront20: ImageVector
    get() {
        if (_TextPositionFront20 != null) {
            return _TextPositionFront20!!
        }
        _TextPositionFront20 = ImageVector.Builder(
            name = "TextPositionFront20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-13f)
                close()
                moveToRelative(3f, 8f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(11f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(11f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(13f)
                close()
                moveTo(10f, 5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.46f, 3f)
                horizontalLineToRelative(-1.01f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.9f, 0f)
                horizontalLineTo(6.54f)
                curveToRelative(0.24f, -1.7f, 1.7f, -3f, 3.46f, -3f)
                close()
                moveTo(3.5f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-13f)
                close()
            }
        }.build()
        return _TextPositionFront20!!
    }

@Suppress("ObjectPropertyName")
private var _TextPositionFront20: ImageVector? = null
