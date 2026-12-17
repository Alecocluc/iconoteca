package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Compose32: ImageVector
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
                moveTo(18.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-11f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 8.5f)
                verticalLineToRelative(16.18f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 28f)
                horizontalLineToRelative(16f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineToRelative(11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-16f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.73f)
                verticalLineTo(8.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 4f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(9.65f, -0.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-15.79f, 15.8f)
                lineTo(12f, 20f)
                lineToRelative(0.35f, -1.06f)
                lineToRelative(15.8f, -15.8f)
                close()
            }
        }.build()
        return _Compose32!!
    }

@Suppress("ObjectPropertyName")
private var _Compose32: ImageVector? = null
