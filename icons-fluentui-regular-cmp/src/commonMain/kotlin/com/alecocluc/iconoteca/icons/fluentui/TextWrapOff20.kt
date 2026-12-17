package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextWrapOff20: ImageVector
    get() {
        if (_TextWrapOff20 != null) {
            return _TextWrapOff20!!
        }
        _TextWrapOff20 = ImageVector.Builder(
            name = "TextWrapOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(3.29f, 4f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.8f)
                lineToRelative(4f, 4f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6.8f)
                lineToRelative(2.52f, 2.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, 0.12f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-0.64f, -0.65f)
                horizontalLineToRelative(2.58f)
                lineToRelative(2.86f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(13.3f, 14f)
                horizontalLineToRelative(-1.58f)
                lineToRelative(0.64f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.12f, -0.17f)
                lineToRelative(0.82f, 0.82f)
                close()
                moveToRelative(-2.17f, -5f)
                lineToRelative(1f, 1f)
                horizontalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, true, 0.12f, 4f)
                lineToRelative(0.84f, 0.84f)
                arcTo(3f, 3f, 0f, false, false, 16f, 9f)
                horizontalLineToRelative(-4.88f)
                close()
                moveToRelative(-5f, -5f)
                lineToRelative(1f, 1f)
                horizontalLineTo(17.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6.12f)
                close()
                moveTo(2f, 14.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _TextWrapOff20!!
    }

@Suppress("ObjectPropertyName")
private var _TextWrapOff20: ImageVector? = null
