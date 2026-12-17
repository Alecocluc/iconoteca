package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextHeader4LinesCaret16: ImageVector
    get() {
        if (_TextHeader4LinesCaret16 != null) {
            return _TextHeader4LinesCaret16!!
        }
        _TextHeader4LinesCaret16 = ImageVector.Builder(
            name = "TextHeader4LinesCaret16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.25f, 12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(12.5f)
                close()
                moveToRelative(0f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(12.5f)
                close()
                moveTo(1.75f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(7.91f, 0.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.34f, 0.46f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.59f, -1.21f)
                lineToRelative(2.75f, -3.5f)
                close()
                moveTo(14.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.85f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1f, -1f)
                arcTo(0.5f, 0.5f, 0f, false, true, 12.5f, 4f)
                horizontalLineToRelative(2f)
                close()
                moveTo(9.04f, 5.5f)
                horizontalLineToRelative(0.46f)
                verticalLineToRelative(-0.58f)
                lineToRelative(-0.46f, 0.58f)
                close()
            }
        }.build()
        return _TextHeader4LinesCaret16!!
    }

@Suppress("ObjectPropertyName")
private var _TextHeader4LinesCaret16: ImageVector? = null
