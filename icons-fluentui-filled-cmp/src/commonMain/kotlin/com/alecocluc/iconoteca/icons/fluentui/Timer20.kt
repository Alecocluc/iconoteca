package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Timer20: ImageVector
    get() {
        if (_Timer20 != null) {
            return _Timer20!!
        }
        _Timer20 = ImageVector.Builder(
            name = "Timer20",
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
                moveTo(16.5f, 11f)
                arcToRelative(7f, 7f, 0f, true, true, -14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveTo(9f, 6.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                close()
            }
        }.build()
        return _Timer20!!
    }

@Suppress("ObjectPropertyName")
private var _Timer20: ImageVector? = null
