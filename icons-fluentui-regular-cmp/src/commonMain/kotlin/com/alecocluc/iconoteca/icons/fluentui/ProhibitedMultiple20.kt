package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ProhibitedMultiple20: ImageVector
    get() {
        if (_ProhibitedMultiple20 != null) {
            return _ProhibitedMultiple20!!
        }
        _ProhibitedMultiple20 = ImageVector.Builder(
            name = "ProhibitedMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.76f, 4.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.11f, -0.34f)
                lineToRelative(-8.45f, 8.45f)
                arcToRelative(6f, 6f, 0f, false, true, 0.34f, -8.11f)
                close()
                moveToRelative(0.37f, 8.82f)
                lineToRelative(8.45f, -8.45f)
                arcToRelative(6f, 6f, 0f, false, true, -8.45f, 8.45f)
                close()
                moveToRelative(8.82f, -9.53f)
                arcToRelative(7f, 7f, 0f, true, false, -9.9f, 9.9f)
                arcToRelative(7f, 7f, 0f, false, false, 9.9f, -9.9f)
                close()
                moveTo(17f, 9f)
                curveToRelative(0f, 1.37f, -0.34f, 2.66f, -0.95f, 3.79f)
                arcToRelative(6.02f, 6.02f, 0f, false, true, -3.26f, 3.26f)
                arcToRelative(7.97f, 7.97f, 0f, false, true, -5.17f, 0.83f)
                arcToRelative(7f, 7f, 0f, false, false, 9.26f, -9.26f)
                curveToRelative(0.08f, 0.45f, 0.12f, 0.9f, 0.12f, 1.38f)
                close()
            }
        }.build()
        return _ProhibitedMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _ProhibitedMultiple20: ImageVector? = null
