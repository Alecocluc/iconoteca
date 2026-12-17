package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Timer1020: ImageVector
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
                moveTo(7.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(7.66f, 1.93f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.71f, 0.7f)
                lineToRelative(1.41f, 1.42f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.71f, -0.7f)
                lineToRelative(-1.41f, -1.42f)
                close()
                moveTo(16.43f, 10f)
                curveToRelative(-0.98f, 0.02f, -1.86f, 0.44f, -2.48f, 1.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.92f, -1.02f)
                lineToRelative(-1.5f, 0.5f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11f, 13.5f)
                verticalLineToRelative(4.34f)
                arcTo(7.03f, 7.03f, 0f, false, true, 2.5f, 11f)
                arcToRelative(7f, 7f, 0f, false, true, 13.93f, -1f)
                close()
                moveTo(9f, 10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(5f, 3f)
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
