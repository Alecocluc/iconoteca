package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Chat: ImageVector
    get() {
        if (_Chat != null) {
            return _Chat!!
        }
        _Chat = ImageVector.Builder(
            name = "Chat",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 64f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(82.5f)
                lineTo(50.42f, 236.11f)
                arcToRelative(0.69f, 0.69f, 0f, false, true, -0.13f, 0.11f)
                arcTo(15.89f, 15.89f, 0f, false, true, 40f, 240f)
                arcToRelative(16.05f, 16.05f, 0f, false, true, -6.79f, -1.52f)
                arcTo(15.84f, 15.84f, 0f, false, true, 24f, 224f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 40f, 48f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 64f)
                close()
            }
        }.build()
        return _Chat!!
    }

@Suppress("ObjectPropertyName")
private var _Chat: ImageVector? = null
