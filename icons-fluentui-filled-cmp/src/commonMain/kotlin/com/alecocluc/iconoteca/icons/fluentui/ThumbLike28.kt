package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ThumbLike28: ImageVector
    get() {
        if (_ThumbLike28 != null) {
            return _ThumbLike28!!
        }
        _ThumbLike28 = ImageVector.Builder(
            name = "ThumbLike28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.12f, 1.12f)
                curveToRelative(-0.88f, -0.25f, -1.58f, 0.38f, -1.82f, 0.98f)
                lineToRelative(-0.26f, 0.66f)
                curveToRelative(-2f, 5.1f, -3.83f, 9.74f, -8.6f, 12.16f)
                arcToRelative(2.96f, 2.96f, 0f, false, false, -1.66f, 3.09f)
                lineToRelative(0.42f, 2.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 2.67f, 2.98f)
                lineToRelative(7.69f, 2.2f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, 8.47f, -5.15f)
                lineToRelative(1.23f, -6.04f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.68f, -4.5f)
                horizontalLineToRelative(-2.17f)
                curveToRelative(0.35f, -1.5f, 0.5f, -3.22f, 0.35f, -4.73f)
                curveToRelative(-0.18f, -1.77f, -0.86f, -3.66f, -2.64f, -4.15f)
                close()
            }
        }.build()
        return _ThumbLike28!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbLike28: ImageVector? = null
