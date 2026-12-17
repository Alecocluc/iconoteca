package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMaximizeVertical48: ImageVector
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
                moveTo(22.5f, 4.13f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2f, 0f)
                lineToRelative(5.06f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.99f, 2.24f)
                lineTo(25f, 8.6f)
                verticalLineToRelative(9.16f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineTo(8.59f)
                lineToRelative(-2.57f, 2.28f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2f, -2.24f)
                lineToRelative(5.07f, -4.5f)
                close()
                moveToRelative(2f, 39.73f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2f, 0f)
                lineToRelative(-5f, -4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2f, -2.22f)
                lineToRelative(2.5f, 2.24f)
                verticalLineToRelative(-9.13f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                verticalLineToRelative(9.13f)
                lineToRelative(2.5f, -2.24f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2f, 2.22f)
                lineToRelative(-5f, 4.5f)
                close()
                moveTo(8.25f, 22.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(31.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineTo(8.25f)
                close()
            }
        }.build()
        return _ArrowMaximizeVertical48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMaximizeVertical48: ImageVector? = null
