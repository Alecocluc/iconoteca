package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowMaximizeVertical48: ImageVector
    get() {
        if (_ArrowMaximizeVertical48 != null) {
            return _ArrowMaximizeVertical48!!
        }
        _ArrowMaximizeVertical48 = ImageVector.Builder(
            name = "ArrowMaximizeVertical48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.69f, 4.3f)
                curveToRelative(0.47f, -0.4f, 1.16f, -0.4f, 1.62f, 0f)
                lineToRelative(5.25f, 4.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.63f, 1.9f)
                lineToRelative(-3.18f, -2.73f)
                verticalLineToRelative(9.78f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(7.97f)
                lineToRelative(-3.19f, 2.73f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.62f, -1.9f)
                lineToRelative(5.25f, -4.5f)
                close()
                moveToRelative(2.06f, 35.73f)
                lineToRelative(3.18f, -2.73f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.63f, 1.9f)
                lineToRelative(-5.25f, 4.5f)
                curveToRelative(-0.47f, 0.4f, -1.16f, 0.4f, -1.63f, 0f)
                lineToRelative(-5.24f, -4.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.62f, -1.9f)
                lineToRelative(3.19f, 2.73f)
                verticalLineToRelative(-9.78f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(9.78f)
                close()
                moveTo(7f, 23.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(31.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(8.25f)
                curveTo(7.56f, 25f, 7f, 24.44f, 7f, 23.75f)
                close()
            }
        }.build()
        return _ArrowMaximizeVertical48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximizeVertical48: ImageVector? = null
