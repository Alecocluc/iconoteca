package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Elevator32: ImageVector
    get() {
        if (_Elevator32 != null) {
            return _Elevator32!!
        }
        _Elevator32 = ImageVector.Builder(
            name = "Elevator32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 21.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-6.09f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, 1.42f)
                lineToRelative(1.3f, -1.3f)
                verticalLineToRelative(6.09f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                close()
                moveToRelative(14f, -9.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6.09f)
                lineToRelative(-1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.42f)
                lineToRelative(-1.3f, 1.3f)
                verticalLineTo(12f)
                close()
                moveToRelative(-17f, -8f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 8.5f)
                verticalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 28f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 25.5f, 4f)
                horizontalLineToRelative(-19f)
                close()
                moveTo(4f, 8.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 6f)
                horizontalLineTo(15f)
                verticalLineToRelative(20f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 23.5f)
                verticalLineToRelative(-15f)
                close()
                moveTo(17f, 26f)
                verticalLineTo(6f)
                horizontalLineToRelative(8.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 28f, 8.5f)
                verticalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _Elevator32!!
    }

@Suppress("ObjectPropertyName")
private var _Elevator32: ImageVector? = null
