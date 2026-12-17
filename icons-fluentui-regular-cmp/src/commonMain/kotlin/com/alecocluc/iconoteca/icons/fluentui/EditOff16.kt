package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EditOff16: ImageVector
    get() {
        if (_EditOff16 != null) {
            return _EditOff16!!
        }
        _EditOff16 = ImageVector.Builder(
            name = "EditOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.8f, 6.5f)
                lineTo(1.14f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(9.5f, 10.21f)
                lineToRelative(-3.14f, 3.13f)
                curveToRelative(-0.37f, 0.38f, -0.84f, 0.64f, -1.35f, 0.78f)
                lineToRelative(-3.39f, 0.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.6f)
                lineToRelative(0.86f, -3.39f)
                curveToRelative(0.14f, -0.51f, 0.4f, -0.98f, 0.78f, -1.35f)
                lineTo(5.79f, 6.5f)
                close()
                moveToRelative(3f, 3f)
                lineTo(6.5f, 7.2f)
                lineToRelative(-3.14f, 3.14f)
                curveToRelative(-0.24f, 0.25f, -0.42f, 0.56f, -0.5f, 0.9f)
                lineToRelative(-0.67f, 2.57f)
                lineToRelative(2.57f, -0.66f)
                curveToRelative(0.34f, -0.1f, 0.65f, -0.27f, 0.9f, -0.51f)
                lineTo(8.79f, 9.5f)
                close()
                moveToRelative(3.24f, -3.25f)
                lineToRelative(-1.83f, 1.84f)
                lineToRelative(0.7f, 0.7f)
                lineToRelative(3.33f, -3.32f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, -3.71f, -3.7f)
                lineTo(7.2f, 5.08f)
                lineToRelative(0.7f, 0.7f)
                lineToRelative(1.84f, -1.83f)
                lineToRelative(2.3f, 2.29f)
                close()
                moveToRelative(-0.8f, -3.78f)
                arcToRelative(1.62f, 1.62f, 0f, true, true, 2.29f, 2.3f)
                lineToRelative(-0.78f, 0.77f)
                lineToRelative(-2.3f, -2.29f)
                lineToRelative(0.79f, -0.78f)
                close()
            }
        }.build()
        return _EditOff16!!
    }

@Suppress("ObjectPropertyName")
private var _EditOff16: ImageVector? = null
