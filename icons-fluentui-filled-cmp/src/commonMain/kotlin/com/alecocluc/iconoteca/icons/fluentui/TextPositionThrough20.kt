package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPositionThrough20: ImageVector
    get() {
        if (_TextPositionThrough20 != null) {
            return _TextPositionThrough20!!
        }
        _TextPositionThrough20 = ImageVector.Builder(
            name = "TextPositionThrough20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-13f)
                close()
                moveTo(7.75f, 8.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.5f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(3.75f, 3.75f, 0f, true, false, -7.5f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(-5f, 7f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(13.75f, -3.75f)
                horizontalLineToRelative(-1.75f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(-13f, 0f)
                horizontalLineToRelative(1.75f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(5.25f, -3f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(-3.5f, -3f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.75f)
                close()
                moveToRelative(11.25f, 0f)
                horizontalLineToRelative(-1.75f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(-2.63f, -3f)
                curveToRelative(0.32f, 0.45f, 0.57f, 0.95f, 0.71f, 1.5f)
                horizontalLineToRelative(1.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.63f)
                close()
                moveToRelative(-7.74f, 0f)
                curveToRelative(-0.32f, 0.45f, -0.57f, 0.95f, -0.71f, 1.5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.63f)
                close()
            }
        }.build()
        return _TextPositionThrough20!!
    }

@Suppress("ObjectPropertyName")
private var _TextPositionThrough20: ImageVector? = null
