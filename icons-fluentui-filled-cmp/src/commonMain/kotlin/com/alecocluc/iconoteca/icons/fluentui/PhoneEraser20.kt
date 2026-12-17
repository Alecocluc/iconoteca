package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneEraser20: ImageVector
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
                moveTo(12.6f, 2f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5.11f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.4f, -0.12f)
                lineTo(8.72f, 9.4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -3.54f)
                lineTo(12.6f, 2f)
                close()
                moveToRelative(-2.1f, 12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
            }
        }.build()
        return _PhoneEraser20!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneEraser20: ImageVector? = null
