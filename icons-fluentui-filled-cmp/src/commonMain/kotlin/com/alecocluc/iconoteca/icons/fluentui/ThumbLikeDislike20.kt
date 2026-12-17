package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ThumbLikeDislike20: ImageVector
    get() {
        if (_ThumbLikeDislike20 != null) {
            return _ThumbLikeDislike20!!
        }
        _ThumbLikeDislike20 = ImageVector.Builder(
            name = "ThumbLikeDislike20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 6f)
                horizontalLineToRelative(-0.73f)
                curveToRelative(0.13f, -0.3f, 0.26f, -0.7f, 0.34f, -1.11f)
                curveToRelative(0.1f, -0.5f, 0.14f, -1.06f, -0.02f, -1.58f)
                curveToRelative(-0.17f, -0.55f, -0.56f, -1f, -1.23f, -1.23f)
                curveToRelative(-0.86f, -0.3f, -1.6f, 0.31f, -1.92f, 0.92f)
                lineTo(3.14f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.97f, 1.02f)
                lineTo(1f, 7.17f)
                arcToRelative(2f, 2f, 0f, false, false, -0.88f, 2.44f)
                lineToRelative(0.3f, 0.83f)
                arcToRelative(2f, 2f, 0f, false, false, 1.32f, 1.22f)
                lineToRelative(4.24f, 1.24f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.1f, -1.66f)
                lineTo(9.9f, 8.6f)
                arcTo(2f, 2f, 0f, false, false, 8f, 6f)
                close()
                moveToRelative(4.73f, 8f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, true, -1.91f, -2.59f)
                lineToRelative(0.82f, -2.65f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 7.1f)
                lineToRelative(4.24f, 1.24f)
                arcToRelative(2f, 2f, 0f, false, true, 1.31f, 1.22f)
                lineToRelative(0.31f, 0.84f)
                arcToRelative(2f, 2f, 0f, false, true, -0.88f, 2.43f)
                lineToRelative(-1.16f, 0.67f)
                curveToRelative(-0.41f, 0.24f, -0.75f, 0.59f, -0.97f, 1.02f)
                lineTo(15.56f, 17f)
                curveToRelative(-0.31f, 0.61f, -1.06f, 1.22f, -1.92f, 0.93f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, -1.23f, -1.24f)
                arcToRelative(3.24f, 3.24f, 0f, false, true, -0.02f, -1.57f)
                curveToRelative(0.08f, -0.41f, 0.21f, -0.8f, 0.34f, -1.12f)
                close()
            }
        }.build()
        return _ThumbLikeDislike20!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbLikeDislike20: ImageVector? = null
