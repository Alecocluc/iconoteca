package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ThumbLike48: ImageVector
    get() {
        if (_ThumbLike48 != null) {
            return _ThumbLike48!!
        }
        _ThumbLike48 = ImageVector.Builder(
            name = "ThumbLike48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28.23f, 1.99f)
                curveToRelative(-1.65f, -0.49f, -2.96f, 0.71f, -3.39f, 1.88f)
                lineToRelative(-0.67f, 1.86f)
                curveToRelative(-0.84f, 2.31f, -1.45f, 4f, -2.3f, 5.72f)
                curveToRelative(-2.64f, 5.4f, -6.03f, 9.62f, -12.35f, 12.53f)
                arcToRelative(5.61f, 5.61f, 0f, false, false, -3.2f, 6.52f)
                lineToRelative(1.23f, 4.43f)
                arcToRelative(7.25f, 7.25f, 0f, false, false, 5.3f, 5.1f)
                lineToRelative(14.06f, 3.38f)
                arcTo(9.25f, 9.25f, 0f, false, false, 38f, 36.85f)
                lineToRelative(3.34f, -12.22f)
                arcTo(5.25f, 5.25f, 0f, false, false, 36.26f, 18f)
                horizontalLineToRelative(-5.04f)
                arcToRelative(29.55f, 29.55f, 0f, false, false, 1.24f, -8.15f)
                arcToRelative(12.1f, 12.1f, 0f, false, false, -0.87f, -4.76f)
                arcToRelative(5.32f, 5.32f, 0f, false, false, -3.36f, -3.1f)
                close()
            }
        }.build()
        return _ThumbLike48!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbLike48: ImageVector? = null
