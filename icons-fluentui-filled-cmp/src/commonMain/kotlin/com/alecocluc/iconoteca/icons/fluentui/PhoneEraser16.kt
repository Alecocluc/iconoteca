package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneEraser16: ImageVector
    get() {
        if (_PhoneEraser16 != null) {
            return _PhoneEraser16!!
        }
        _PhoneEraser16 = ImageVector.Builder(
            name = "PhoneEraser16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.94f, 1.35f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineToRelative(1.59f, 1.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-4.59f, 4.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 0f)
                lineTo(6.35f, 8.06f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(4.59f, -4.59f)
                close()
                moveTo(10.29f, 8f)
                lineTo(8f, 5.7f)
                lineToRelative(-0.94f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(1.59f, 1.59f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineTo(10.3f, 8f)
                close()
                moveToRelative(-4.56f, 0.77f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -3.54f)
                lineToRelative(4.13f, -4.12f)
                curveToRelative(-0.2f, -0.07f, -0.4f, -0.11f, -0.61f, -0.11f)
                horizontalLineToRelative(-4.5f)
                curveTo(3.78f, 1f, 3f, 1.78f, 3f, 2.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-3.04f)
                lineToRelative(-0.15f, 0.14f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.53f, 0f)
                lineTo(5.73f, 8.77f)
                close()
                moveTo(6f, 12f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _PhoneEraser16!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneEraser16: ImageVector? = null
