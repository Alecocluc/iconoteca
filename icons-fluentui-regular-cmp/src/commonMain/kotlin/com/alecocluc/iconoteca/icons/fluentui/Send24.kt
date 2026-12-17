package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Send24: ImageVector
    get() {
        if (_Send24 != null) {
            return _Send24!!
        }
        _Send24 = ImageVector.Builder(
            name = "Send24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.7f, 12f)
                lineTo(2.3f, 3.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.94f, -0.98f)
                lineToRelative(0.1f, 0.04f)
                lineToRelative(18f, 9f)
                curveToRelative(0.51f, 0.26f, 0.54f, 0.97f, 0.1f, 1.28f)
                lineToRelative(-0.1f, 0.06f)
                lineToRelative(-18f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.07f, -0.85f)
                lineToRelative(0.03f, -0.1f)
                lineTo(5.7f, 12f)
                lineTo(2.3f, 3.27f)
                lineTo(5.7f, 12f)
                close()
                moveTo(4.4f, 4.54f)
                lineToRelative(2.61f, 6.7f)
                lineToRelative(6.63f, 0.01f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 0.38f, -0.27f, 0.7f, -0.64f, 0.74f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineTo(7f)
                lineToRelative(-2.6f, 6.7f)
                lineTo(19.31f, 12f)
                lineTo(4.4f, 4.54f)
                close()
            }
        }.build()
        return _Send24!!
    }

@Suppress("ObjectPropertyName")
private var _Send24: ImageVector? = null
