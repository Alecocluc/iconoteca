package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextboxRotate9024: ImageVector
    get() {
        if (_TextboxRotate9024 != null) {
            return _TextboxRotate9024!!
        }
        _TextboxRotate9024 = ImageVector.Builder(
            name = "TextboxRotate9024",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 18.25f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18.25f, 21f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 18.25f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                horizontalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 21f, 5.75f)
                verticalLineToRelative(12.5f)
                close()
                moveToRelative(-1.5f, 0f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(5.75f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                close()
                moveToRelative(-7f, -4f)
                verticalLineToRelative(-7.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0.1f)
                verticalLineToRelative(7.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, -0.1f)
                close()
                moveToRelative(-4f, -7.5f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, -0.1f)
                verticalLineToRelative(0.1f)
                close()
                moveToRelative(8f, 10.5f)
                verticalLineTo(6.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0.1f)
                verticalLineToRelative(10.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, -0.1f)
                close()
            }
        }.build()
        return _TextboxRotate9024!!
    }

@Suppress("ObjectPropertyName")
private var _TextboxRotate9024: ImageVector? = null
