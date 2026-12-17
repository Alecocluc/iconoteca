package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextWrapOff16: ImageVector
    get() {
        if (_TextWrapOff16 != null) {
            return _TextWrapOff16!!
        }
        _TextWrapOff16 = ImageVector.Builder(
            name = "TextWrapOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.8f, 12.5f)
                lineToRelative(2.35f, 2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(2.39f, 3.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.36f, 1.41f)
                horizontalLineToRelative(1.04f)
                lineTo(6.3f, 7f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5.04f)
                lineToRelative(1.58f, 1.57f)
                lineToRelative(-1.15f, 1.15f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-0.22f, -0.22f)
                horizontalLineToRelative(1.23f)
                close()
                moveTo(9.11f, 7f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(1.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.67f, 2.3f)
                lineTo(14f, 11.87f)
                arcTo(2.74f, 2.74f, 0f, false, false, 12.25f, 7f)
                horizontalLineTo(9.12f)
                close()
                moveToRelative(-4f, -4f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(6.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(5.12f)
                close()
                moveTo(2f, 11.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _TextWrapOff16!!
    }

@Suppress("ObjectPropertyName")
private var _TextWrapOff16: ImageVector? = null
