package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Compose28: ImageVector
    get() {
        if (_Compose28 != null) {
            return _Compose28!!
        }
        _Compose28 = ImageVector.Builder(
            name = "Compose28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(13f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-9f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(9f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(7f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(8f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(7.3f, -0.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.4f)
                lineTo(13.13f, 16.3f)
                lineTo(11f, 17f)
                lineToRelative(0.7f, -2.12f)
                lineTo(23.3f, 3.29f)
                close()
            }
        }.build()
        return _Compose28!!
    }

@Suppress("ObjectPropertyName")
private var _Compose28: ImageVector? = null
