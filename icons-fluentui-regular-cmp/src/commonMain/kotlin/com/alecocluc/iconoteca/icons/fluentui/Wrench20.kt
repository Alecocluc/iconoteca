package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Wrench20: ImageVector
    get() {
        if (_Wrench20 != null) {
            return _Wrench20!!
        }
        _Wrench20 = ImageVector.Builder(
            name = "Wrench20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.35f, -4.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, 0.8f)
                lineToRelative(-2.3f, 2.3f)
                lineToRelative(1.3f, 1.3f)
                lineToRelative(2.3f, -2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.8f, 0.15f)
                arcTo(4.49f, 4.49f, 0f, false, true, 13.5f, 11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -1.1f, -0.14f)
                lineToRelative(-6.37f, 6.45f)
                arcToRelative(2.36f, 2.36f, 0f, false, true, -3.37f, -3.3f)
                lineToRelative(6.42f, -6.65f)
                arcTo(4.52f, 4.52f, 0f, false, true, 9f, 6.5f)
                close()
                moveTo(13.5f, 3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.39f, 4.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.12f, 0.47f)
                lineTo(3.38f, 14.7f)
                arcToRelative(1.36f, 1.36f, 0f, false, false, 1.94f, 1.9f)
                lineToRelative(6.57f, -6.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.51f, -0.12f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.53f, -4.05f)
                lineToRelative(-2.08f, 2.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2.07f, -2.08f)
                arcTo(3.52f, 3.52f, 0f, false, false, 13.5f, 3f)
                close()
            }
        }.build()
        return _Wrench20!!
    }

@Suppress("ObjectPropertyName")
private var _Wrench20: ImageVector? = null
