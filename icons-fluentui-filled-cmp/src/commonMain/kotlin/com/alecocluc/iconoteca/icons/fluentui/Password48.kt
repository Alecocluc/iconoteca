package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Password48: ImageVector
    get() {
        if (_Password48 != null) {
            return _Password48!!
        }
        _Password48 = ImageVector.Builder(
            name = "Password48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 16.25f)
                curveTo(4f, 12.8f, 6.8f, 10f, 10.25f, 10f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 10f, 44f, 12.8f, 44f, 16.25f)
                verticalLineToRelative(15.5f)
                curveTo(44f, 35.2f, 41.2f, 38f, 37.75f, 38f)
                horizontalLineToRelative(-27.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 31.75f)
                verticalLineToRelative(-15.5f)
                close()
                moveToRelative(8.13f, 4.12f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineTo(12.23f, 24f)
                lineToRelative(-1.86f, 1.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineTo(14f, 25.77f)
                lineToRelative(1.87f, 1.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(15.77f, 24f)
                lineToRelative(1.86f, -1.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineTo(14f, 22.23f)
                lineToRelative(-1.87f, -1.86f)
                close()
                moveToRelative(9.24f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.76f)
                lineTo(23.23f, 24f)
                lineToRelative(-1.86f, 1.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineTo(25f, 25.77f)
                lineToRelative(1.87f, 1.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(26.77f, 24f)
                lineToRelative(1.86f, -1.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineTo(25f, 22.23f)
                lineToRelative(-1.87f, -1.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 0f)
                close()
                moveToRelative(11.88f, 5.13f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _Password48!!
    }

@Suppress("ObjectPropertyName")
private var _Password48: ImageVector? = null
