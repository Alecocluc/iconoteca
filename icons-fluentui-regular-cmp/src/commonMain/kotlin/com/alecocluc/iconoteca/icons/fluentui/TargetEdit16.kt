package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TargetEdit16: ImageVector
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
                moveTo(9f, 8f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveTo(8f, 4.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -0.95f, 6.87f)
                curveToRelative(0.09f, -0.12f, 0.19f, -0.23f, 0.3f, -0.34f)
                lineToRelative(0.53f, -0.53f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 2.62f, -2.62f)
                lineToRelative(0.86f, -0.86f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8f, 4.5f)
                close()
                moveToRelative(4.64f, 1.63f)
                arcToRelative(5f, 5f, 0f, true, false, -6.28f, 6.6f)
                lineToRelative(-0.01f, 0.06f)
                lineToRelative(-0.23f, 0.9f)
                arcToRelative(6f, 6f, 0f, true, true, 7.54f, -7.68f)
                curveToRelative(-0.34f, -0.03f, -0.7f, 0f, -1.02f, 0.12f)
                close()
                moveTo(8.3f, 11.48f)
                lineToRelative(3.18f, -3.18f)
                lineToRelative(0.85f, -0.85f)
                arcToRelative(1.56f, 1.56f, 0f, false, true, 2.2f, 2.2f)
                lineToRelative(-4.28f, 4.3f)
                curveToRelative(-0.36f, 0.35f, -0.8f, 0.6f, -1.3f, 0.73f)
                lineToRelative(-1.2f, 0.3f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.74f, -0.74f)
                lineToRelative(0.07f, -0.3f)
                lineToRelative(0.23f, -0.9f)
                lineToRelative(0.02f, -0.08f)
                curveToRelative(0.13f, -0.46f, 0.37f, -0.88f, 0.7f, -1.22f)
                lineToRelative(0.27f, -0.26f)
                close()
            }
        }.build()
        return _TargetEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _TargetEdit16: ImageVector? = null
