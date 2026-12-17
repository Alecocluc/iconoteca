package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneSpanOut20: ImageVector
    get() {
        if (_PhoneSpanOut20 != null) {
            return _PhoneSpanOut20!!
        }
        _PhoneSpanOut20 = ImageVector.Builder(
            name = "PhoneSpanOut20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(3.09f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6.91f, 9f)
                horizontalLineToRelative(0.59f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                horizontalLineToRelative(-0.59f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 13.91f)
                verticalLineTo(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-2.09f)
                arcTo(1.5f, 1.5f, 0f, false, true, 13.09f, 12f)
                horizontalLineToRelative(-0.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(0.59f)
                arcTo(1.5f, 1.5f, 0f, false, true, 15f, 7.09f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(7f)
                close()
                moveToRelative(7.85f, 6.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(15.29f, 10f)
                horizontalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                lineToRelative(-2f, -2f)
                close()
                moveTo(4.71f, 10f)
                lineToRelative(1.14f, -1.15f)
                horizontalLineToRelative(0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.71f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, 0.35f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(4.71f, 11f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(4.7f)
                close()
            }
        }.build()
        return _PhoneSpanOut20!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneSpanOut20: ImageVector? = null
