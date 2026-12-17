package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Luggage32: ImageVector
    get() {
        if (_Luggage32 != null) {
            return _Luggage32!!
        }
        _Luggage32 = ImageVector.Builder(
            name = "Luggage32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(1f, -11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2f)
                horizontalLineTo(9.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 5f, 9.5f)
                verticalLineToRelative(15f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4f, 4.47f)
                verticalLineTo(30f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-1.03f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4f, -4.47f)
                verticalLineToRelative(-15f)
                arcTo(4.5f, 4.5f, 0f, false, false, 22.5f, 5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(11f)
                close()
                moveToRelative(11.5f, 26f)
                horizontalLineToRelative(-13f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 24.5f)
                verticalLineToRelative(-15f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 7f)
                horizontalLineToRelative(13f)
                arcTo(2.5f, 2.5f, 0f, false, true, 25f, 9.5f)
                verticalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                close()
                moveToRelative(-4f, -24f)
                verticalLineToRelative(2f)
                horizontalLineTo(14f)
                verticalLineTo(3f)
                horizontalLineToRelative(4.5f)
                close()
            }
        }.build()
        return _Luggage32!!
    }

@Suppress("ObjectPropertyName")
private var _Luggage32: ImageVector? = null
