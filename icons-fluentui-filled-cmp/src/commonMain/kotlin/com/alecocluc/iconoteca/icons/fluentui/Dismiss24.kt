package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Dismiss24: ImageVector
    get() {
        if (_Dismiss24 != null) {
            return _Dismiss24!!
        }
        _Dismiss24 = ImageVector.Builder(
            name = "Dismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4.21f, 4.39f)
                lineToRelative(0.08f, -0.1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, -0.08f)
                lineToRelative(0.1f, 0.08f)
                lineTo(12f, 10.6f)
                lineToRelative(6.3f, -6.3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.42f)
                lineTo(13.42f, 12f)
                lineToRelative(6.3f, 6.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, 1.31f)
                lineToRelative(-0.08f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 0.08f)
                lineToRelative(-0.1f, -0.08f)
                lineTo(12f, 13.4f)
                lineToRelative(-6.3f, 6.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineTo(10.58f, 12f)
                lineToRelative(-6.3f, -6.3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.08f, -1.31f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(-0.08f, 0.1f)
                close()
            }
        }.build()
        return _Dismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _Dismiss24: ImageVector? = null
