package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlertUrgent16: ImageVector
    get() {
        if (_AlertUrgent16 != null) {
            return _AlertUrgent16!!
        }
        _AlertUrgent16 = ImageVector.Builder(
            name = "AlertUrgent16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.7f, 1.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.92f)
                lineToRelative(0.28f, 0.15f)
                arcToRelative(7.21f, 7.21f, 0f, false, true, 2.49f, 2.48f)
                curveToRelative(1.02f, 1.7f, 0.95f, 3.52f, 0.93f, 3.86f)
                verticalLineToRelative(0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.02f)
                arcToRelative(7.87f, 7.87f, 0f, false, false, -0.06f, -1.43f)
                arcToRelative(7.8f, 7.8f, 0f, false, false, -4.24f, -6f)
                close()
                moveToRelative(0.1f, 2.56f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.57f, 0.82f)
                arcToRelative(3.53f, 3.53f, 0f, false, true, 1.54f, 2.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.06f)
                arcToRelative(3.35f, 3.35f, 0f, false, false, -0.06f, -0.61f)
                arcTo(4.6f, 4.6f, 0f, false, false, 11.31f, 4f)
                curveToRelative(-0.28f, -0.26f, -0.52f, -0.41f, -0.52f, -0.41f)
                close()
                moveToRelative(-8.26f, 7.1f)
                arcToRelative(4f, 4f, 0f, false, true, 6.93f, -4f)
                lineToRelative(0.82f, 1.43f)
                lineToRelative(1.9f, 1.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.04f, 0.84f)
                lineToRelative(-2.53f, 1.46f)
                lineToRelative(-2.74f, 1.58f)
                lineToRelative(-2.53f, 1.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.74f, -0.38f)
                lineToRelative(-0.25f, -2.34f)
                lineToRelative(-0.82f, -1.42f)
                close()
                moveToRelative(0.86f, -0.5f)
                lineToRelative(0.88f, 1.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.06f, 0.2f)
                lineToRelative(0.18f, 1.68f)
                lineToRelative(6.46f, -3.73f)
                lineToRelative(-1.37f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.14f, -0.15f)
                lineTo(8.6f, 7.2f)
                arcToRelative(3f, 3f, 0f, false, false, -5.2f, 3f)
                close()
                moveToRelative(3.85f, 4.14f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 3f, -1.74f)
                lineToRelative(-3f, 1.74f)
                close()
            }
        }.build()
        return _AlertUrgent16!!
    }

@Suppress("ObjectPropertyName")
private var _AlertUrgent16: ImageVector? = null
