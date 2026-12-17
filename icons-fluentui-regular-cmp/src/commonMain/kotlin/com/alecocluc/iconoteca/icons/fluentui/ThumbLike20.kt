package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ThumbLike20: ImageVector
    get() {
        if (_ThumbLike20 != null) {
            return _ThumbLike20!!
        }
        _ThumbLike20 = ImageVector.Builder(
            name = "ThumbLike20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.05f, 2.3f)
                curveToRelative(0.34f, -0.98f, 1.63f, -1.43f, 2.43f, -0.6f)
                curveToRelative(0.17f, 0.17f, 0.33f, 0.36f, 0.44f, 0.52f)
                curveToRelative(0.32f, 0.48f, 0.45f, 1.12f, 0.5f, 1.73f)
                curveToRelative(0.05f, 0.63f, 0.02f, 1.3f, -0.05f, 1.91f)
                curveToRelative(-0.06f, 0.62f, -0.16f, 1.18f, -0.24f, 1.59f)
                verticalLineToRelative(0.05f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, true, 2.95f, 3.54f)
                lineToRelative(-0.69f, 3.76f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -5.6f, 3.53f)
                lineToRelative(-5.6f, -1.52f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.8f, -1.92f)
                lineToRelative(-0.35f, -1.77f)
                curveToRelative(-0.28f, -1.39f, 0.78f, -2.56f, 1.9f, -3f)
                curveToRelative(0.33f, -0.13f, 0.62f, -0.3f, 0.85f, -0.5f)
                curveToRelative(1.7f, -1.5f, 2.32f, -2.72f, 3.38f, -4.84f)
                curveToRelative(0.36f, -0.71f, 0.72f, -1.68f, 1f, -2.49f)
                close()
                moveToRelative(1.97f, 5.58f)
                verticalLineToRelative(-0.04f)
                arcToRelative(13.7f, 13.7f, 0f, false, false, 0.13f, -0.58f)
                curveToRelative(0.08f, -0.4f, 0.17f, -0.93f, 0.23f, -1.5f)
                curveToRelative(0.06f, -0.58f, 0.09f, -1.18f, 0.04f, -1.73f)
                arcToRelative(2.73f, 2.73f, 0f, false, false, -0.33f, -1.25f)
                arcToRelative(3.26f, 3.26f, 0f, false, false, -0.33f, -0.39f)
                curveToRelative(-0.2f, -0.2f, -0.63f, -0.16f, -0.76f, 0.23f)
                curveToRelative(-0.29f, 0.82f, -0.67f, 1.83f, -1.05f, 2.6f)
                curveToRelative(-1.07f, 2.14f, -1.76f, 3.5f, -3.62f, 5.15f)
                curveToRelative(-0.34f, 0.3f, -0.74f, 0.52f, -1.13f, 0.68f)
                curveToRelative(-0.88f, 0.34f, -1.45f, 1.14f, -1.3f, 1.87f)
                lineToRelative(0.35f, 1.77f)
                curveToRelative(0.11f, 0.56f, 0.53f, 1f, 1.08f, 1.15f)
                lineToRelative(5.6f, 1.53f)
                curveToRelative(1.98f, 0.54f, 4f, -0.73f, 4.36f, -2.75f)
                lineToRelative(0.68f, -3.76f)
                arcToRelative(2f, 2f, 0f, false, false, -1.96f, -2.36f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.62f)
                close()
            }
        }.build()
        return _ThumbLike20!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbLike20: ImageVector? = null
