package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Send20: ImageVector
    get() {
        if (_Send20 != null) {
            return _Send20!!
        }
        _Send20 = ImageVector.Builder(
            name = "Send20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.18f, 2.11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, -0.06f)
                lineToRelative(15f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.9f)
                lineToRelative(-15f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.58f)
                lineTo(3.98f, 10f)
                lineTo(2.02f, 2.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.16f, -0.52f)
                close()
                moveToRelative(2.7f, 8.39f)
                lineToRelative(-1.61f, 6.06f)
                lineTo(16.38f, 10f)
                lineTo(3.27f, 3.44f)
                lineTo(4.88f, 9.5f)
                horizontalLineToRelative(6.62f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(4.88f)
                close()
            }
        }.build()
        return _Send20!!
    }

@Suppress("ObjectPropertyName")
private var _Send20: ImageVector? = null
