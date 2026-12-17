package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneEraser16: ImageVector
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
                moveTo(10f, 10.88f)
                verticalLineToRelative(2.37f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4.13f)
                lineToRelative(0.91f, -0.91f)
                arcTo(1.75f, 1.75f, 0f, false, false, 9.25f, 1f)
                horizontalLineToRelative(-4.5f)
                curveTo(3.78f, 1f, 3f, 1.78f, 3f, 2.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-3.13f)
                lineToRelative(-0.23f, 0.23f)
                curveToRelative(-0.23f, 0.23f, -0.5f, 0.4f, -0.77f, 0.53f)
                close()
                moveTo(5.5f, 12.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(7.56f, -11.15f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineTo(6.35f, 5.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(1.59f, 1.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineToRelative(4.59f, -4.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineToRelative(-1.59f, -1.59f)
                close()
                moveTo(8f, 5.71f)
                lineTo(10.3f, 8f)
                lineToRelative(-0.95f, 0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineTo(7.06f, 7.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineTo(8f, 5.7f)
                close()
            }
        }.build()
        return _PhoneEraser16!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneEraser16: ImageVector? = null
