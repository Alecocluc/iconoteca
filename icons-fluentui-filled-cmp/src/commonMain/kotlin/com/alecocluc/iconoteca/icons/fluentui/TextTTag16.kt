package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextTTag16: ImageVector
    get() {
        if (_TextTTag16 != null) {
            return _TextTTag16!!
        }
        _TextTTag16 = ImageVector.Builder(
            name = "TextTTag16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4.75f)
                verticalLineToRelative(-1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(1.75f)
                verticalLineToRelative(7f)
                horizontalLineTo(7f)
                arcTo(0.75f, 0.75f, 0f, false, false, 7f, 13f)
                horizontalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.25f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(1.75f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
                moveTo(4.25f, 6.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0.06f)
                lineTo(1.19f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1f)
                lineToRelative(2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.06f, -1.06f)
                lineTo(2.75f, 9.5f)
                lineToRelative(1.56f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.06f, -1.06f)
                close()
                moveToRelative(8.56f, 0.06f)
                lineToRelative(2f, 2.25f)
                curveToRelative(0.25f, 0.29f, 0.25f, 0.71f, 0f, 1f)
                lineToRelative(-2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.12f, -1f)
                lineToRelative(1.56f, -1.75f)
                lineToRelative(-1.56f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.12f, -1f)
                close()
            }
        }.build()
        return _TextTTag16!!
    }

@Suppress("ObjectPropertyName")
private var _TextTTag16: ImageVector? = null
