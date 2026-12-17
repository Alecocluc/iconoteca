package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PlayCircleHintHalf20: ImageVector
    get() {
        if (_PlayCircleHintHalf20 != null) {
            return _PlayCircleHintHalf20!!
        }
        _PlayCircleHintHalf20 = ImageVector.Builder(
            name = "PlayCircleHintHalf20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                curveToRelative(0.53f, 0f, 1.06f, 0.05f, 1.56f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.2f, 0.98f)
                arcTo(7.04f, 7.04f, 0f, false, false, 9.82f, 3f)
                arcToRelative(7f, 7f, 0f, true, false, 1.56f, 13.87f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.2f, 0.98f)
                arcToRelative(8.03f, 8.03f, 0f, false, true, -7.61f, -2.6f)
                arcToRelative(7.97f, 7.97f, 0f, false, true, 0.58f, -11.1f)
                arcTo(7.97f, 7.97f, 0f, false, true, 10f, 2f)
                close()
                moveToRelative(3.75f, 1.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.14f)
                arcToRelative(8.04f, 8.04f, 0f, false, true, 2.2f, 2.2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.83f, 0.56f)
                arcToRelative(7.04f, 7.04f, 0f, false, false, -1.93f, -1.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.14f, -0.7f)
                close()
                moveToRelative(3.51f, 4.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.59f, 0.39f)
                arcToRelative(8.03f, 8.03f, 0f, false, true, 0f, 3.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.98f, -0.2f)
                arcToRelative(7.04f, 7.04f, 0f, false, false, 0f, -2.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.39f, -0.58f)
                close()
                moveToRelative(-0.75f, 5.7f)
                curveToRelative(0.23f, 0.16f, 0.3f, 0.47f, 0.14f, 0.7f)
                arcToRelative(8.04f, 8.04f, 0f, false, true, -2.2f, 2.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.56f, -0.83f)
                arcToRelative(7.04f, 7.04f, 0f, false, false, 1.93f, -1.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.14f)
                close()
                moveTo(10f, 16f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveTo(8f, 7.83f)
                curveToRelative(0f, -0.57f, 0.63f, -0.94f, 1.13f, -0.65f)
                lineToRelative(4.12f, 2.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.86f)
                lineToRelative(-4.12f, 2.39f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 12.17f)
                verticalLineTo(7.83f)
                close()
            }
        }.build()
        return _PlayCircleHintHalf20!!
    }

@Suppress("ObjectPropertyName")
private var _PlayCircleHintHalf20: ImageVector? = null
