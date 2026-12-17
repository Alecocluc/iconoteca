package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextFont16: ImageVector
    get() {
        if (_TextFont16 != null) {
            return _TextFont16!!
        }
        _TextFont16 = ImageVector.Builder(
            name = "TextFont16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.75f, 2f)
                curveToRelative(0.2f, 0f, 0.4f, 0.13f, 0.47f, 0.32f)
                lineToRelative(1.73f, 4.61f)
                lineToRelative(-0.55f, 1.4f)
                lineToRelative(-0.3f, -0.83f)
                horizontalLineTo(3.4f)
                lineToRelative(-0.44f, 1.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, -0.36f)
                lineToRelative(2.25f, -6f)
                arcTo(0.5f, 0.5f, 0f, false, true, 4.75f, 2f)
                close()
                moveToRelative(-0.97f, 4.5f)
                horizontalLineToRelative(1.94f)
                lineToRelative(-0.97f, -2.58f)
                lineToRelative(-0.97f, 2.58f)
                close()
                moveTo(6.7f, 10.3f)
                verticalLineToRelative(0.03f)
                lineTo(5.65f, 13f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.77f)
                lineToRelative(0.78f, -2f)
                horizontalLineToRelative(3.98f)
                lineToRelative(0.78f, 2f)
                horizontalLineToRelative(-0.77f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(2.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.17f)
                lineTo(9.97f, 4.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.94f, 0f)
                lineToRelative(-2.33f, 6f)
                close()
                moveToRelative(4.4f, -0.3f)
                horizontalLineTo(7.9f)
                lineToRelative(1.6f, -4.13f)
                lineToRelative(1.6f, 4.13f)
                close()
            }
        }.build()
        return _TextFont16!!
    }

@Suppress("ObjectPropertyName")
private var _TextFont16: ImageVector? = null
