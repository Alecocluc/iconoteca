package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PlayCircleHintHalf24: ImageVector
    get() {
        if (_PlayCircleHintHalf24 != null) {
            return _PlayCircleHintHalf24!!
        }
        _PlayCircleHintHalf24 = ImageVector.Builder(
            name = "PlayCircleHintHalf24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3.5f)
                horizontalLineToRelative(-0.27f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 1.93f, 16.84f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.3f, 1.47f)
                arcToRelative(10.05f, 10.05f, 0f, false, true, -9.57f, -3.33f)
                arcToRelative(9.96f, 9.96f, 0f, false, true, 0.74f, -13.75f)
                arcToRelative(9.97f, 9.97f, 0f, false, true, 8.82f, -2.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.29f, 1.47f)
                curveToRelative(-0.54f, -0.1f, -1.1f, -0.16f, -1.66f, -0.16f)
                close()
                moveToRelative(4.52f, 0.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, -0.22f)
                curveToRelative(1.09f, 0.73f, 2.03f, 1.67f, 2.76f, 2.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.25f, 0.84f)
                arcToRelative(8.55f, 8.55f, 0f, false, false, -2.35f, -2.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.2f, -1.04f)
                close()
                moveToRelative(4.4f, 5.56f)
                curveToRelative(0.41f, -0.08f, 0.8f, 0.18f, 0.89f, 0.59f)
                arcToRelative(10.05f, 10.05f, 0f, false, true, 0f, 3.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.47f, -0.29f)
                arcToRelative(8.54f, 8.54f, 0f, false, false, 0f, -3.32f)
                curveToRelative(-0.08f, -0.4f, 0.18f, -0.8f, 0.59f, -0.88f)
                close()
                moveToRelative(-0.81f, 7.06f)
                curveToRelative(0.34f, 0.23f, 0.44f, 0.7f, 0.2f, 1.04f)
                arcToRelative(10.05f, 10.05f, 0f, false, true, -2.75f, 2.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.84f, -1.25f)
                arcToRelative(8.55f, 8.55f, 0f, false, false, 2.35f, -2.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, -0.2f)
                close()
                moveToRelative(-9.25f, -8.37f)
                arcTo(1.25f, 1.25f, 0f, false, false, 9f, 9.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.95f, 1.02f, 1.55f, 1.86f, 1.09f)
                lineToRelative(5.75f, -3.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.3f)
                lineToRelative(-5.75f, -3.2f)
                close()
            }
        }.build()
        return _PlayCircleHintHalf24!!
    }

@Suppress("ObjectPropertyName")
private var _PlayCircleHintHalf24: ImageVector? = null
