package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextboxRotate9024: ImageVector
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
                moveTo(18.25f, 21f)
                arcTo(2.75f, 2.75f, 0f, false, false, 21f, 18.25f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18.25f, 3f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 5.75f)
                verticalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 5.75f, 21f)
                horizontalLineToRelative(12.5f)
                close()
                moveToRelative(-5.75f, -6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-7.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, -0.1f)
                verticalLineToRelative(7.6f)
                close()
                moveToRelative(-4f, -7.5f)
                verticalLineToRelative(10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, -0.1f)
                verticalLineToRelative(0.1f)
                close()
                moveToRelative(8f, 10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, -0.1f)
                verticalLineToRelative(10.6f)
                close()
            }
        }.build()
        return _TextboxRotate9024!!
    }

@Suppress("ObjectPropertyName")
private var _TextboxRotate9024: ImageVector? = null
