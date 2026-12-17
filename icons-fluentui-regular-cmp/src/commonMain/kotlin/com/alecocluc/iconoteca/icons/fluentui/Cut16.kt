package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cut16: ImageVector
    get() {
        if (_Cut16 != null) {
            return _Cut16!!
        }
        _Cut16 = ImageVector.Builder(
            name = "Cut16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.78f, 1.08f)
                curveToRelative(0.23f, 0.16f, 0.29f, 0.47f, 0.14f, 0.7f)
                lineTo(9.21f, 5.85f)
                lineToRelative(-0.61f, -0.91f)
                lineToRelative(2.48f, -3.72f)
                arcToRelative(0.51f, 0.51f, 0f, false, true, 0.7f, -0.14f)
                close()
                moveToRelative(-0.95f, 9.01f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -0.9f, 0.46f)
                lineTo(8f, 7.65f)
                lineToRelative(-1.93f, 2.9f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -0.9f, -0.46f)
                lineToRelative(2.22f, -3.35f)
                lineToRelative(-3.3f, -4.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.83f, -0.56f)
                lineToRelative(5.9f, 8.87f)
                close()
                moveTo(3f, 12.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
            }
        }.build()
        return _Cut16!!
    }

@Suppress("ObjectPropertyName")
private var _Cut16: ImageVector? = null
