package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Send28: ImageVector
    get() {
        if (_Send28 != null) {
            return _Send28!!
        }
        _Send28 = ImageVector.Builder(
            name = "Send28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.04f, 4.08f)
                arcTo(1.25f, 1.25f, 0f, false, true, 3.8f, 2.62f)
                lineToRelative(21.5f, 10.25f)
                curveToRelative(0.95f, 0.46f, 0.95f, 1.8f, 0f, 2.26f)
                lineTo(3.79f, 25.38f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.75f, -1.45f)
                lineTo(4.7f, 14f)
                lineTo(2.04f, 4.08f)
                close()
                moveToRelative(4.01f, 10.67f)
                lineTo(3.63f, 23.8f)
                lineTo(24.17f, 14f)
                lineTo(3.63f, 4.21f)
                lineToRelative(2.42f, 9.04f)
                horizontalLineToRelative(11.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(6.05f)
                close()
            }
        }.build()
        return _Send28!!
    }

@Suppress("ObjectPropertyName")
private var _Send28: ImageVector? = null
