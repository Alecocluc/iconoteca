package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Send28: ImageVector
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
                moveTo(3.79f, 2.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.75f, 1.46f)
                lineToRelative(2.02f, 7.53f)
                arcToRelative(1f, 1f, 0f, false, false, 0.82f, 0.73f)
                lineToRelative(9.89f, 1.41f)
                curveToRelative(0.28f, 0.04f, 0.28f, 0.46f, 0f, 0.5f)
                lineToRelative(-9.88f, 1.4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.83f, 0.74f)
                lineToRelative(-2.02f, 7.54f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.75f, 1.45f)
                lineToRelative(21.5f, -10.25f)
                curveToRelative(0.95f, -0.45f, 0.95f, -1.8f, 0f, -2.26f)
                lineTo(3.79f, 2.62f)
                close()
            }
        }.build()
        return _Send28!!
    }

@Suppress("ObjectPropertyName")
private var _Send28: ImageVector? = null
