package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TargetEdit16: ImageVector
    get() {
        if (_TargetEdit16 != null) {
            return _TargetEdit16!!
        }
        _TargetEdit16 = ImageVector.Builder(
            name = "TargetEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(4.5f, 8f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 6.86f, -0.98f)
                lineToRelative(-1.4f, 1.4f)
                arcTo(2f, 2f, 0f, false, false, 8f, 6f)
                arcToRelative(2f, 2f, 0f, true, false, 0.42f, 3.95f)
                lineToRelative(-1.08f, 1.08f)
                lineToRelative(-0.3f, 0.34f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4.5f, 8f)
                close()
                moveTo(8f, 3.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.18f, 2.83f)
                curveToRelative(0.45f, -0.26f, 0.97f, -0.37f, 1.48f, -0.32f)
                arcToRelative(6f, 6f, 0f, true, false, -7.54f, 7.69f)
                lineToRelative(0.23f, -0.91f)
                curveToRelative(0.04f, -0.19f, 0.1f, -0.36f, 0.18f, -0.54f)
                arcTo(4.5f, 4.5f, 0f, false, true, 8f, 3.5f)
                close()
                moveToRelative(3.49f, 4.8f)
                lineTo(8.3f, 11.48f)
                lineToRelative(-0.26f, 0.26f)
                arcToRelative(2.77f, 2.77f, 0f, false, false, -0.73f, 1.29f)
                lineToRelative(-0.23f, 0.9f)
                lineToRelative(-0.07f, 0.31f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.73f, 0.74f)
                lineToRelative(1.22f, -0.3f)
                curveToRelative(0.48f, -0.12f, 0.93f, -0.38f, 1.29f, -0.73f)
                lineToRelative(4.28f, -4.29f)
                arcToRelative(1.56f, 1.56f, 0f, false, false, -2.09f, -2.31f)
                lineToRelative(-0.11f, 0.1f)
                lineToRelative(-0.85f, 0.85f)
                close()
            }
        }.build()
        return _TargetEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _TargetEdit16: ImageVector? = null
