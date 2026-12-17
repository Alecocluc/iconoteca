package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pulse20: ImageVector
    get() {
        if (_Pulse20 != null) {
            return _Pulse20!!
        }
        _Pulse20 = ImageVector.Builder(
            name = "Pulse20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.48f, 0.37f)
                lineToRelative(3.05f, 11.3f)
                lineToRelative(2.5f, -8.31f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.94f, -0.04f)
                lineTo(15.35f, 10f)
                horizontalLineToRelative(2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, -0.32f)
                lineToRelative(-0.98f, -2.62f)
                lineToRelative(-2.57f, 8.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.96f, -0.01f)
                lineTo(6.99f, 5.37f)
                lineToRelative(-1.5f, 5.27f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 11f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.12f)
                lineToRelative(1.9f, -6.64f)
                arcTo(0.5f, 0.5f, 0f, false, true, 7f, 3f)
                close()
            }
        }.build()
        return _Pulse20!!
    }

@Suppress("ObjectPropertyName")
private var _Pulse20: ImageVector? = null
