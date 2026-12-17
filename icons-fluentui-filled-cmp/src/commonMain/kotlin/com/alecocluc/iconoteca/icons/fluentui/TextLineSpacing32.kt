package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextLineSpacing32: ImageVector
    get() {
        if (_TextLineSpacing32 != null) {
            return _TextLineSpacing32!!
        }
        _TextLineSpacing32 = ImageVector.Builder(
            name = "TextLineSpacing32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.25f, 18f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(5.48f)
                lineToRelative(0.87f, -0.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                lineToRelative(-3f, 3f)
                curveToRelative(-0.45f, 0.46f, -1.18f, 0.49f, -1.67f, 0.09f)
                lineToRelative(-0.1f, -0.09f)
                lineToRelative(-3f, -3f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.77f, -1.76f)
                lineToRelative(0.87f, 0.86f)
                verticalLineToRelative(-5.48f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveToRelative(-11.5f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(9.5f)
                close()
                moveToRelative(5f, -9f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(4.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(14.5f)
                close()
                moveToRelative(5.71f, -11.72f)
                curveToRelative(0.5f, -0.4f, 1.22f, -0.37f, 1.67f, 0.09f)
                lineToRelative(3f, 3f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.76f, 1.76f)
                lineToRelative(-0.87f, -0.86f)
                verticalLineToRelative(5.48f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(7.27f)
                lineToRelative(-0.87f, 0.86f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.76f, -1.76f)
                lineToRelative(3f, -3f)
                lineToRelative(0.1f, -0.09f)
                close()
                moveTo(13.75f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(9.5f)
                close()
            }
        }.build()
        return _TextLineSpacing32!!
    }

@Suppress("ObjectPropertyName")
private var _TextLineSpacing32: ImageVector? = null
