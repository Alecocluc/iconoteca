package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CodeVb16: ImageVector
    get() {
        if (_CodeVb16 != null) {
            return _CodeVb16!!
        }
        _CodeVb16 = ImageVector.Builder(
            name = "CodeVb16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.28f, 7.9f)
                arcTo(2.25f, 2.25f, 0f, false, false, 11.75f, 4f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.5f)
                horizontalLineTo(12f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 1.28f, -4.1f)
                close()
                moveTo(13f, 6.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.25f, 1.25f)
                horizontalLineTo(10f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.75f)
                arcTo(1.25f, 1.25f, 0f, false, true, 13f, 6.25f)
                close()
                moveTo(12f, 11f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(2f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                close()
                moveTo(7.97f, 4.67f)
                lineToRelative(-2.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, 0f)
                lineToRelative(-2.5f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.94f, -0.34f)
                lineTo(5f, 10.01f)
                lineToRelative(2.03f, -5.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.94f, 0.34f)
                close()
            }
        }.build()
        return _CodeVb16!!
    }

@Suppress("ObjectPropertyName")
private var _CodeVb16: ImageVector? = null
