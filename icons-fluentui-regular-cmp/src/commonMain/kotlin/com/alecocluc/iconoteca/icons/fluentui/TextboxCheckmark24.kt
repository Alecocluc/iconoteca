package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextboxCheckmark24: ImageVector
    get() {
        if (_TextboxCheckmark24 != null) {
            return _TextboxCheckmark24!!
        }
        _TextboxCheckmark24 = ImageVector.Builder(
            name = "TextboxCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 21f)
                horizontalLineToRelative(6.27f)
                curveToRelative(-0.3f, -0.46f, -0.53f, -0.97f, -0.7f, -1.5f)
                horizontalLineTo(5.74f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(5.56f)
                curveToRelative(0.53f, 0.18f, 1.04f, 0.42f, 1.5f, 0.71f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18.25f, 3f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 5.75f)
                verticalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 5.75f, 21f)
                close()
                moveToRelative(5.33f, -4.5f)
                curveToRelative(0.08f, -0.52f, 0.22f, -1.03f, 0.42f, -1.5f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, 1.5f)
                horizontalLineToRelative(4.43f)
                close()
                moveToRelative(2.27f, -4f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 1.61f, -0.99f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.6f, -0.5f)
                lineToRelative(-0.11f, -0.01f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, 1.5f)
                horizontalLineTo(13.35f)
                close()
                moveToRelative(-6.6f, -4f)
                horizontalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, -1.5f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, 1.5f)
                horizontalLineToRelative(0.1f)
                close()
                moveToRelative(16.25f, 9f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3.65f, 3.64f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _TextboxCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _TextboxCheckmark24: ImageVector? = null
