package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AddSubtractCircle20: ImageVector
    get() {
        if (_AddSubtractCircle20 != null) {
            return _AddSubtractCircle20!!
        }
        _AddSubtractCircle20 = ImageVector.Builder(
            name = "AddSubtractCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 12.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(-3f, -7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(8f)
                verticalLineToRelative(-1f)
                close()
                moveTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, -4.58f, -1.7f)
                lineToRelative(9.87f, -9.88f)
                arcTo(7f, 7f, 0f, false, true, 10f, 17f)
                close()
                moveToRelative(-5.3f, -2.42f)
                arcToRelative(7f, 7f, 0f, false, true, 9.87f, -9.87f)
                lineToRelative(-9.86f, 9.87f)
                close()
            }
        }.build()
        return _AddSubtractCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _AddSubtractCircle20: ImageVector? = null
