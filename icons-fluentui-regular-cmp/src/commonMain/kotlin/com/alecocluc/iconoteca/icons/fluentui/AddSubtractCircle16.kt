package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AddSubtractCircle16: ImageVector
    get() {
        if (_AddSubtractCircle16 != null) {
            return _AddSubtractCircle16!!
        }
        _AddSubtractCircle16 = ImageVector.Builder(
            name = "AddSubtractCircle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 10.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(-3f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.8f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1f)
                close()
                moveTo(8f, 15f)
                arcTo(7f, 7f, 0f, true, false, 8f, 1f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(5.98f, 5.98f, 0f, false, true, -3.87f, -1.42f)
                lineToRelative(8.45f, -8.45f)
                arcTo(6f, 6f, 0f, false, true, 8f, 14f)
                close()
                moveToRelative(-4.58f, -2.13f)
                arcToRelative(6f, 6f, 0f, false, true, 8.46f, -8.46f)
                lineToRelative(-8.46f, 8.46f)
                close()
            }
        }.build()
        return _AddSubtractCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _AddSubtractCircle16: ImageVector? = null
