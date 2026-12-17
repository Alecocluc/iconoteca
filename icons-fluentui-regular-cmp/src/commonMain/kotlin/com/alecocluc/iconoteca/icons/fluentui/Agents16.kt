package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Agents16: ImageVector
    get() {
        if (_Agents16 != null) {
            return _Agents16!!
        }
        _Agents16 = ImageVector.Builder(
            name = "Agents16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.1f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, 0.25f)
                lineToRelative(-2.6f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.5f)
                lineToRelative(2.5f, 4.34f)
                arcToRelative(0.83f, 0.83f, 0f, false, false, 1.5f, -0.17f)
                lineToRelative(2.9f, -9.14f)
                arcToRelative(1.83f, 1.83f, 0f, false, true, 3.32f, -0.37f)
                lineToRelative(2.5f, 4.34f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 1.5f)
                lineToRelative(-2.6f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, 0.75f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.43f, -0.25f)
                lineToRelative(2.6f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.5f)
                lineToRelative(-2.5f, -4.34f)
                arcToRelative(0.83f, 0.83f, 0f, false, false, -1.5f, 0.17f)
                lineToRelative(-2.9f, 9.14f)
                arcToRelative(1.83f, 1.83f, 0f, false, true, -3.32f, 0.37f)
                lineTo(1.2f, 8.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -1.5f)
                lineToRelative(2.6f, -4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.1f, 2f)
                horizontalLineToRelative(2.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5.1f)
                close()
            }
        }.build()
        return _Agents16!!
    }

@Suppress("ObjectPropertyName")
private var _Agents16: ImageVector? = null
