package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarDismiss20: ImageVector
    get() {
        if (_StarDismiss20 != null) {
            return _StarDismiss20!!
        }
        _StarDismiss20 = ImageVector.Builder(
            name = "StarDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.1f, 2.9f)
                arcToRelative(1f, 1f, 0f, false, true, 1.8f, 0f)
                lineToRelative(1.93f, 3.91f)
                lineToRelative(4.31f, 0.63f)
                arcToRelative(1f, 1f, 0f, false, true, 0.56f, 1.7f)
                lineToRelative(-0.55f, 0.54f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, -1f, -0.43f)
                lineToRelative(0.85f, -0.82f)
                lineToRelative(-4.32f, -0.63f)
                arcToRelative(1f, 1f, 0f, false, true, -0.75f, -0.55f)
                lineTo(10f, 3.35f)
                lineToRelative(-1.93f, 3.9f)
                arcToRelative(1f, 1f, 0f, false, true, -0.75f, 0.55f)
                lineTo(3f, 8.43f)
                lineToRelative(3.12f, 3.04f)
                arcToRelative(1f, 1f, 0f, false, true, 0.3f, 0.89f)
                lineToRelative(-0.75f, 4.3f)
                lineToRelative(3.34f, -1.76f)
                curveToRelative(0.03f, 0.36f, 0.09f, 0.7f, 0.18f, 1.04f)
                lineToRelative(-3.05f, 1.6f)
                arcToRelative(1f, 1f, 0f, false, true, -1.45f, -1.05f)
                lineToRelative(0.74f, -4.3f)
                lineTo(2.3f, 9.14f)
                arcToRelative(1f, 1f, 0f, false, true, 0.56f, -1.7f)
                lineToRelative(4.31f, -0.63f)
                lineTo(9.1f, 2.9f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.65f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.15f, 1.14f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.14f, -1.15f)
                lineToRelative(1.14f, -1.15f)
                close()
            }
        }.build()
        return _StarDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _StarDismiss20: ImageVector? = null
