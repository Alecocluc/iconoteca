package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle616: ImageVector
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
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcTo(7f, 7f, 0f, false, false, 8f, 1f)
                close()
                moveToRelative(1.04f, 7.14f)
                curveToRelative(0.2f, 0.23f, 0.34f, 0.56f, 0.34f, 0.98f)
                arcTo(1.38f, 1.38f, 0f, true, true, 8f, 7.75f)
                curveToRelative(0.5f, 0f, 0.83f, 0.17f, 1.04f, 0.39f)
                close()
                moveToRelative(0.73f, -0.68f)
                curveToRelative(0.42f, 0.45f, 0.6f, 1.05f, 0.6f, 1.67f)
                arcTo(2.38f, 2.38f, 0f, false, true, 8f, 11.5f)
                curveToRelative(-0.91f, 0f, -1.63f, -0.39f, -2.1f, -1.06f)
                arcTo(4.23f, 4.23f, 0f, false, true, 5.25f, 8f)
                curveToRelative(0f, -0.9f, 0.2f, -1.75f, 0.65f, -2.4f)
                arcTo(2.46f, 2.46f, 0f, false, true, 8f, 4.5f)
                curveToRelative(0.98f, 0f, 1.72f, 0.48f, 2.17f, 1.21f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.84f, 0.53f)
                arcTo(1.48f, 1.48f, 0f, false, false, 8f, 5.5f)
                curveToRelative(-0.58f, 0f, -0.99f, 0.25f, -1.28f, 0.66f)
                arcToRelative(2.9f, 2.9f, 0f, false, false, -0.44f, 1.33f)
                arcTo(2.37f, 2.37f, 0f, false, true, 8f, 6.75f)
                curveToRelative(0.74f, 0f, 1.35f, 0.25f, 1.77f, 0.71f)
                close()
            }
        }.build()
        return _NumberCircle616!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle616: ImageVector? = null
