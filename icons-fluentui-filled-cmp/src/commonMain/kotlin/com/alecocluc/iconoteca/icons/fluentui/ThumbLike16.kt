package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ThumbLike16: ImageVector
    get() {
        if (_ThumbLike16 != null) {
            return _ThumbLike16!!
        }
        _ThumbLike16 = ImageVector.Builder(
            name = "ThumbLike16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.58f, 1.05f)
                curveToRelative(-0.75f, -0.2f, -1.34f, 0.35f, -1.55f, 0.87f)
                curveToRelative(-0.24f, 0.6f, -0.45f, 1.02f, -0.7f, 1.53f)
                curveToRelative(-0.16f, 0.3f, -0.33f, 0.65f, -0.53f, 1.09f)
                curveToRelative(-0.48f, 1f, -0.95f, 1.65f, -1.3f, 2.04f)
                arcToRelative(4.06f, 4.06f, 0f, false, true, -0.5f, 0.49f)
                horizontalLineToRelative(-0.02f)
                lineTo(3.11f, 8.19f)
                arcToRelative(2f, 2f, 0f, false, false, -0.86f, 2.43f)
                lineToRelative(0.52f, 1.38f)
                arcToRelative(2f, 2f, 0f, false, false, 1.28f, 1.2f)
                lineToRelative(5.35f, 1.69f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.15f, -1.68f)
                lineToRelative(1.36f, -4.65f)
                arcTo(2f, 2f, 0f, false, false, 12f, 6f)
                horizontalLineToRelative(-1.38f)
                lineToRelative(0.2f, -0.74f)
                curveToRelative(0.13f, -0.56f, 0.24f, -1.2f, 0.23f, -1.74f)
                curveToRelative(-0.01f, -0.5f, -0.06f, -1.02f, -0.27f, -1.46f)
                curveToRelative(-0.22f, -0.48f, -0.6f, -0.83f, -1.19f, -1f)
                close()
                moveToRelative(-4.6f, 6.03f)
                close()
            }
        }.build()
        return _ThumbLike16!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbLike16: ImageVector? = null
