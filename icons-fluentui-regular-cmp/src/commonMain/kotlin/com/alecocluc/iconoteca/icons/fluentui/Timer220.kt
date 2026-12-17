package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Timer220: ImageVector
    get() {
        if (_Timer220 != null) {
            return _Timer220!!
        }
        _Timer220 = ImageVector.Builder(
            name = "Timer220",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(7.45f, 1.43f)
                curveToRelative(0.2f, -0.2f, 0.51f, -0.2f, 0.7f, 0f)
                lineToRelative(1.42f, 1.41f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.71f)
                lineToRelative(-1.42f, -1.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.71f)
                close()
                moveTo(9f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(3f, 11.04f)
                arcTo(6.98f, 6.98f, 0f, false, true, 2.5f, 11f)
                arcToRelative(7f, 7f, 0f, false, true, 13.95f, -0.87f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -1.03f, -0.13f)
                arcToRelative(6f, 6f, 0f, true, false, -3.23f, 6.37f)
                arcTo(3.5f, 3.5f, 0f, false, false, 12f, 17.5f)
                verticalLineToRelative(0.04f)
                close()
                moveTo(15.5f, 11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 1.5f, 1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(14f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
        }.build()
        return _Timer220!!
    }

@Suppress("ObjectPropertyName")
private var _Timer220: ImageVector? = null
