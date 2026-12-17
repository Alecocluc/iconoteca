package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatArrowBack16: ImageVector
    get() {
        if (_ChatArrowBack16 != null) {
            return _ChatArrowBack16!!
        }
        _ChatArrowBack16 = ImageVector.Builder(
            name = "ChatArrowBack16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 6.96f, 6.29f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -7.67f, 7.67f)
                arcToRelative(6.96f, 6.96f, 0f, false, true, -2.83f, -0.92f)
                lineToRelative(-2.8f, 0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.63f)
                lineToRelative(0.93f, -2.8f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(2.5f, 5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(-0.9f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(7.15f, 9.65f)
                arcToRelative(0.49f, 0.49f, 0f, false, false, 0f, 0.7f)
                lineTo(8.9f, 12.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-0.9f, -0.9f)
                horizontalLineToRelative(1.55f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, -2.75f)
                horizontalLineTo(8.71f)
                lineToRelative(0.9f, -0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _ChatArrowBack16!!
    }

@Suppress("ObjectPropertyName")
private var _ChatArrowBack16: ImageVector? = null
