package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Compose32: ImageVector
    get() {
        if (_Compose32 != null) {
            return _Compose32!!
        }
        _Compose32 = ImageVector.Builder(
            name = "Compose32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 8.5f)
                verticalLineToRelative(16f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineToRelative(16f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(10.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-16f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-16f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 4f)
                horizontalLineTo(18f)
                close()
                moveToRelative(9.3f, -0.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.4f)
                lineTo(14.13f, 19.3f)
                lineTo(12f, 20f)
                lineToRelative(0.7f, -2.12f)
                lineTo(27.3f, 3.29f)
                close()
            }
        }.build()
        return _Compose32!!
    }

@Suppress("ObjectPropertyName")
private var _Compose32: ImageVector? = null
