package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Drawer24: ImageVector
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
                moveTo(10.25f, 16.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
                moveTo(8.07f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -1.66f, 0.9f)
                lineTo(4.34f, 7f)
                arcTo(2f, 2f, 0f, false, false, 4f, 8.1f)
                verticalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(0.36f)
                lineToRelative(-0.86f, 2f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(15f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                lineToRelative(-0.86f, -2f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(8.1f)
                arcToRelative(2f, 2f, 0f, false, false, -0.34f, -1.1f)
                lineTo(17.6f, 3.9f)
                arcToRelative(2f, 2f, 0f, false, false, -1.66f, -0.9f)
                horizontalLineTo(8.07f)
                close()
                moveTo(18f, 10.5f)
                lineToRelative(-0.86f, -2f)
                horizontalLineToRelative(1.36f)
                verticalLineToRelative(2f)
                horizontalLineTo(18f)
                close()
                moveToRelative(-2.49f, -2f)
                lineToRelative(2.34f, 5.45f)
                lineToRelative(-0.03f, 0.05f)
                horizontalLineTo(6.18f)
                lineToRelative(-0.03f, -0.05f)
                lineTo(8.5f, 8.5f)
                horizontalLineToRelative(7.02f)
                close()
                moveTo(17.86f, 7f)
                horizontalLineTo(6.14f)
                lineToRelative(1.51f, -2.28f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.42f, -0.22f)
                horizontalLineToRelative(7.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.42f, 0.22f)
                lineTo(17.86f, 7f)
                close()
                moveToRelative(-11f, 1.5f)
                lineToRelative(-0.86f, 2f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.36f)
                close()
                moveToRelative(-2.36f, 7f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _Drawer24!!
    }

@Suppress("ObjectPropertyName")
private var _Drawer24: ImageVector? = null
