package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Status32: ImageVector
    get() {
        if (_Status32 != null) {
            return _Status32!!
        }
        _Status32 = ImageVector.Builder(
            name = "Status32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.32f, 3.32f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.36f, 6.36f)
                lineToRelative(-8.66f, 8.66f)
                arcToRelative(3f, 3f, 0f, false, true, -1.29f, 0.76f)
                lineToRelative(-6.45f, 1.86f)
                arcToRelative(1f, 1f, 0f, false, true, -1.24f, -1.24f)
                lineToRelative(1.86f, -6.45f)
                arcToRelative(3f, 3f, 0f, false, true, 0.76f, -1.3f)
                lineToRelative(8.66f, -8.65f)
                close()
                moveTo(16f, 6f)
                curveToRelative(0.48f, 0f, 0.95f, 0.03f, 1.42f, 0.1f)
                lineToRelative(1.69f, -1.7f)
                arcTo(12.02f, 12.02f, 0f, false, false, 4f, 16f)
                arcToRelative(12f, 12f, 0f, true, false, 23.6f, -3.1f)
                lineToRelative(-1.7f, 1.68f)
                arcTo(10f, 10f, 0f, true, true, 16f, 6f)
                close()
            }
        }.build()
        return _Status32!!
    }

@Suppress("ObjectPropertyName")
private var _Status32: ImageVector? = null
