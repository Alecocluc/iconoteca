package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPositionSquareRight20: ImageVector
    get() {
        if (_TextPositionSquareRight20 != null) {
            return _TextPositionSquareRight20!!
        }
        _TextPositionSquareRight20 = ImageVector.Builder(
            name = "TextPositionSquareRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(13f)
                close()
                moveToRelative(-8.5f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(8f)
                close()
                moveToRelative(0.75f, 3.75f)
                arcTo(0.75f, 0.75f, 0f, false, false, 8f, 8.75f)
                horizontalLineTo(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(8f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                close()
                moveTo(8f, 11.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(8f)
                close()
                moveToRelative(9.25f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(13f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                close()
                moveToRelative(-1.5f, -7f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -4.5f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 7.5f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _TextPositionSquareRight20!!
    }

@Suppress("ObjectPropertyName")
private var _TextPositionSquareRight20: ImageVector? = null
