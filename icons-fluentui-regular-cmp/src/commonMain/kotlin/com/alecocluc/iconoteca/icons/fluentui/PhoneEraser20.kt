package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneEraser20: ImageVector
    get() {
        if (_PhoneEraser20 != null) {
            return _PhoneEraser20!!
        }
        _PhoneEraser20 = ImageVector.Builder(
            name = "PhoneEraser20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.58f, 1.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineToRelative(1.86f, 1.86f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-5.14f, 5.14f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 0f)
                lineTo(9.44f, 8.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(5.14f, -5.14f)
                close()
                moveToRelative(-4.43f, 5.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.71f)
                lineTo(12f, 9.85f)
                curveToRelative(0.2f, 0.2f, 0.51f, 0.2f, 0.7f, 0f)
                lineToRelative(1.3f, -1.29f)
                lineTo(11.44f, 6f)
                lineToRelative(-1.3f, 1.3f)
                close()
                moveToRelative(2.38f, -5.2f)
                arcTo(2f, 2f, 0f, false, false, 12f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-4.61f)
                curveToRelative(-0.3f, 0.26f, -0.64f, 0.43f, -1f, 0.53f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5.6f)
                lineToRelative(0.93f, -0.93f)
                close()
                moveTo(7.5f, 14.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _PhoneEraser20!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneEraser20: ImageVector? = null
