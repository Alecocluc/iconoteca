package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarEdit20: ImageVector
    get() {
        if (_StarEdit20 != null) {
            return _StarEdit20!!
        }
        _StarEdit20 = ImageVector.Builder(
            name = "StarEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.9f, 2.9f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                lineTo(7.17f, 6.8f)
                lineToRelative(-4.31f, 0.63f)
                arcToRelative(1f, 1f, 0f, false, false, -0.56f, 1.7f)
                lineToRelative(3.13f, 3.05f)
                lineToRelative(-0.74f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.45f, 1.05f)
                lineToRelative(3.43f, -1.8f)
                curveToRelative(0.16f, -0.4f, 0.4f, -0.76f, 0.7f, -1.07f)
                lineToRelative(0.1f, -0.09f)
                arcToRelative(1f, 1f, 0f, false, false, -0.83f, 0.05f)
                lineToRelative(-3.87f, 2.03f)
                lineToRelative(0.74f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.29f, -0.89f)
                lineTo(3f, 8.43f)
                lineToRelative(4.32f, -0.63f)
                arcToRelative(1f, 1f, 0f, false, false, 0.75f, -0.55f)
                lineTo(10f, 3.35f)
                lineToRelative(1.93f, 3.9f)
                curveToRelative(0.15f, 0.3f, 0.43f, 0.5f, 0.75f, 0.55f)
                lineToRelative(4.32f, 0.63f)
                lineToRelative(-0.72f, 0.7f)
                curveToRelative(0.48f, -0.15f, 1f, -0.17f, 1.49f, -0.06f)
                arcToRelative(1f, 1f, 0f, false, false, -0.63f, -1.63f)
                lineToRelative(-4.31f, -0.63f)
                lineTo(10.9f, 2.9f)
                close()
                moveToRelative(4.9f, 7.65f)
                lineToRelative(-4.82f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -0.58f, 1.02f)
                lineToRelative(-0.37f, 1.5f)
                arcToRelative(0.89f, 0.89f, 0f, false, false, 1.08f, 1.07f)
                lineToRelative(1.5f, -0.37f)
                curveToRelative(0.38f, -0.1f, 0.73f, -0.3f, 1.01f, -0.58f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, -2.64f, -2.64f)
                close()
            }
        }.build()
        return _StarEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _StarEdit20: ImageVector? = null
