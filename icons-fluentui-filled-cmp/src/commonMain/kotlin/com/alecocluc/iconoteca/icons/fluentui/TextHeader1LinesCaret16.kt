package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader1LinesCaret16: ImageVector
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
                moveTo(7.66f, 3.33f)
                close()
                moveTo(1.75f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(10.28f, 2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.47f, -0.3f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.85f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.12f, -0.54f)
                close()
                moveTo(1f, 13.26f)
                curveToRelative(0f, -0.42f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(0.75f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(1.75f)
                close()
                moveToRelative(7.67f, -7.48f)
                curveToRelative(0.34f, 0.08f, 0.58f, 0.38f, 0.58f, 0.73f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineTo(4.58f)
                arcToRelative(3.11f, 3.11f, 0f, false, true, -0.16f, 0.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.68f, -1.34f)
                horizontalLineToRelative(0.01f)
                lineToRelative(0.07f, -0.05f)
                arcToRelative(2.59f, 2.59f, 0f, false, false, 0.43f, -0.33f)
                curveToRelative(0.16f, -0.15f, 0.3f, -0.33f, 0.4f, -0.54f)
                curveToRelative(0.16f, -0.3f, 0.51f, -0.47f, 0.85f, -0.39f)
                close()
            }
        }.build()
        return _TextHeader1LinesCaret16!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader1LinesCaret16: ImageVector? = null
