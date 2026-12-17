package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle616: ImageVector
    get() {
        if (_NumberCircle616 != null) {
            return _NumberCircle616!!
        }
        _NumberCircle616 = ImageVector.Builder(
            name = "NumberCircle616",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 14f)
                arcTo(6f, 6f, 0f, true, false, 8f, 2f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(7f, -6f)
                arcTo(7f, 7f, 0f, true, true, 1f, 8f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-5.96f, 0.14f)
                curveToRelative(0.2f, 0.23f, 0.34f, 0.56f, 0.34f, 0.98f)
                arcTo(1.38f, 1.38f, 0f, true, true, 8f, 7.75f)
                curveToRelative(0.5f, 0f, 0.83f, 0.17f, 1.04f, 0.39f)
                close()
                moveToRelative(0.73f, -0.68f)
                arcTo(2.33f, 2.33f, 0f, false, false, 8f, 6.75f)
                curveToRelative(-0.68f, 0f, -1.29f, 0.28f, -1.72f, 0.74f)
                curveToRelative(0.06f, -0.54f, 0.21f, -1f, 0.44f, -1.33f)
                curveToRelative(0.29f, -0.41f, 0.7f, -0.66f, 1.28f, -0.66f)
                curveToRelative(0.6f, 0f, 1.04f, 0.27f, 1.33f, 0.74f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.84f, -0.53f)
                arcTo(2.47f, 2.47f, 0f, false, false, 8f, 4.5f)
                curveToRelative(-0.92f, 0f, -1.64f, 0.42f, -2.1f, 1.1f)
                arcTo(4.25f, 4.25f, 0f, false, false, 5.25f, 8f)
                curveToRelative(0f, 0.94f, 0.2f, 1.8f, 0.65f, 2.44f)
                arcTo(2.46f, 2.46f, 0f, false, false, 8f, 11.5f)
                arcToRelative(2.38f, 2.38f, 0f, false, false, 2.38f, -2.38f)
                curveToRelative(0f, -0.61f, -0.2f, -1.2f, -0.6f, -1.66f)
                close()
            }
        }.build()
        return _NumberCircle616!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle616: ImageVector? = null
