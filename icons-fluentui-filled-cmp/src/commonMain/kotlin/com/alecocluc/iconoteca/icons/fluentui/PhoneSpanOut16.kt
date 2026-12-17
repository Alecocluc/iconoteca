package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneSpanOut16: ImageVector
    get() {
        if (_PhoneSpanOut16 != null) {
            return _PhoneSpanOut16!!
        }
        _PhoneSpanOut16 = ImageVector.Builder(
            name = "PhoneSpanOut16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2.09f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4.91f, 7f)
                horizontalLineToRelative(0.59f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                horizontalLineToRelative(-0.59f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 11.91f)
                verticalLineTo(13f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.91f, -1.91f)
                horizontalLineToRelative(-0.59f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                horizontalLineToRelative(0.59f)
                arcTo(1.5f, 1.5f, 0f, false, true, 12f, 5.09f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(4.5f, 7f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.14f, 0.35f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, -0.7f)
                lineTo(13.29f, 9f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, -0.5f)
                close()
                moveToRelative(-5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(2.7f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 1f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, 0.35f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(2.71f, 9f)
                horizontalLineTo(5.5f)
                close()
            }
        }.build()
        return _PhoneSpanOut16!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneSpanOut16: ImageVector? = null
