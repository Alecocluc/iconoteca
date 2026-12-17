package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Timer1020: ImageVector
    get() {
        if (_Timer1020 != null) {
            return _Timer1020!!
        }
        _Timer1020 = ImageVector.Builder(
            name = "Timer1020",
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
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-4f)
                close()
                moveTo(9.5f, 18f)
                curveToRelative(0.51f, 0f, 1.02f, -0.06f, 1.5f, -0.16f)
                verticalLineTo(16.8f)
                arcToRelative(6.01f, 6.01f, 0f, true, true, 4.44f, -6.65f)
                curveToRelative(0.31f, -0.1f, 0.65f, -0.15f, 0.99f, -0.16f)
                arcToRelative(7f, 7f, 0f, true, false, -6.93f, 8f)
                close()
                moveToRelative(4.5f, -4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(2.5f, -1.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(-3.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, -0.47f)
                lineToRelative(-1.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.32f, 0.94f)
                lineToRelative(0.84f, -0.28f)
                verticalLineToRelative(6.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Timer1020!!
    }

@Suppress("ObjectPropertyName")
private var _Timer1020: ImageVector? = null
