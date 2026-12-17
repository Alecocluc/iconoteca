package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Drawer24: ImageVector
    get() {
        if (_Drawer24 != null) {
            return _Drawer24!!
        }
        _Drawer24 = ImageVector.Builder(
            name = "Drawer24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.4f, 3.9f)
                arcTo(2f, 2f, 0f, false, true, 8.08f, 3f)
                horizontalLineToRelative(7.86f)
                arcToRelative(2f, 2f, 0f, false, true, 1.66f, 0.9f)
                lineTo(19.66f, 7f)
                arcTo(2f, 2f, 0f, false, true, 20f, 8.1f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-0.36f)
                lineToRelative(0.86f, 2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-15f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 19.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                lineToRelative(0.86f, -2f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(8.1f)
                arcTo(2f, 2f, 0f, false, true, 4.34f, 7f)
                lineTo(6.4f, 3.9f)
                close()
                moveTo(6f, 10.5f)
                lineToRelative(0.86f, -2f)
                horizontalLineTo(5.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(9.51f, -2f)
                horizontalLineTo(8.5f)
                lineToRelative(-2.34f, 5.45f)
                lineToRelative(0.03f, 0.05f)
                horizontalLineToRelative(11.64f)
                lineToRelative(0.03f, -0.05f)
                lineTo(15.5f, 8.5f)
                close()
                moveToRelative(1.63f, 0f)
                lineToRelative(0.86f, 2f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-1.36f)
                close()
                moveToRelative(-6.89f, 8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _Drawer24!!
    }

@Suppress("ObjectPropertyName")
private var _Drawer24: ImageVector? = null
