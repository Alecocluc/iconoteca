package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCircleLeft32: ImageVector
    get() {
        if (_ArrowCircleLeft32 != null) {
            return _ArrowCircleLeft32!!
        }
        _ArrowCircleLeft32 = ImageVector.Builder(
            name = "ArrowCircleLeft32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(30f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, -28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                close()
                moveToRelative(-13.3f, 6.7f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.4f)
                lineTo(12.42f, 17f)
                horizontalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-9.59f)
                lineToRelative(4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineToRelative(-6f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(6f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 0f)
                close()
            }
        }.build()
        return _ArrowCircleLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleLeft32: ImageVector? = null
