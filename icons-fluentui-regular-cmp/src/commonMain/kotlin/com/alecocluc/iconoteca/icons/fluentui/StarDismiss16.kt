package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarDismiss16: ImageVector
    get() {
        if (_StarDismiss16 != null) {
            return _StarDismiss16!!
        }
        _StarDismiss16 = ImageVector.Builder(
            name = "StarDismiss16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.2f, 2.1f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 1.6f, 0f)
                lineTo(10.25f, 5f)
                curveToRelative(-0.36f, 0.02f, -0.7f, 0.07f, -1.04f, 0.16f)
                lineTo(8f, 2.73f)
                lineTo(6.55f, 5.67f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -0.68f, 0.5f)
                lineToRelative(-3.25f, 0.47f)
                lineToRelative(2.35f, 2.3f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.19f, 0.25f)
                arcToRelative(5.51f, 5.51f, 0f, false, false, -0.14f, 1.76f)
                lineToRelative(-0.35f, 2.02f)
                lineToRelative(0.74f, -0.39f)
                curveToRelative(0.13f, 0.31f, 0.28f, 0.61f, 0.46f, 0.89f)
                lineToRelative(-0.91f, 0.48f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, -1.3f, -0.95f)
                lineToRelative(0.57f, -3.39f)
                lineToRelative(-2.46f, -2.4f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 0.5f, -1.53f)
                lineToRelative(3.4f, -0.5f)
                lineTo(7.2f, 2.1f)
                close()
                moveToRelative(7.8f, 8.4f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.65f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(10.5f, 9.79f)
                lineTo(9.35f, 8.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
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
        return _StarDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _StarDismiss16: ImageVector? = null
