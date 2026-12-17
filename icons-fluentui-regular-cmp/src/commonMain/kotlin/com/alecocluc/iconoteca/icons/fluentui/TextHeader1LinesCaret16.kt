package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextHeader1LinesCaret16: ImageVector
    get() {
        if (_TextHeader1LinesCaret16 != null) {
            return _TextHeader1LinesCaret16!!
        }
        _TextHeader1LinesCaret16 = ImageVector.Builder(
            name = "TextHeader1LinesCaret16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(-1f, 8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0f, 3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(11.04f, -9.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.46f, -0.3f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.36f, 0.85f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0f)
                lineToRelative(-1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.11f, -0.54f)
                close()
                moveTo(10f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.95f, -0.22f)
                arcToRelative(2.38f, 2.38f, 0f, false, true, -0.93f, 0.97f)
                lineToRelative(-0.07f, 0.04f)
                lineToRelative(-0.02f, 0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.44f, 0.9f)
                horizontalLineToRelative(0.01f)
                arcTo(2.65f, 2.65f, 0f, false, false, 9f, 3.84f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _TextHeader1LinesCaret16!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader1LinesCaret16: ImageVector? = null
