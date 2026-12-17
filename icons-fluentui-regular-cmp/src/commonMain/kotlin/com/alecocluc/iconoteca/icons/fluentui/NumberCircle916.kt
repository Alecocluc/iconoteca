package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle916: ImageVector
    get() {
        if (_NumberCircle916 != null) {
            return _NumberCircle916!!
        }
        _NumberCircle916 = ImageVector.Builder(
            name = "NumberCircle916",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                close()
                moveTo(1f, 8f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcTo(7f, 7f, 0f, false, true, 1f, 8f)
                close()
                moveToRelative(5.96f, -0.14f)
                arcToRelative(1.43f, 1.43f, 0f, false, true, -0.33f, -0.99f)
                arcTo(1.38f, 1.38f, 0f, true, true, 8f, 8.25f)
                curveToRelative(-0.5f, 0f, -0.83f, -0.17f, -1.04f, -0.39f)
                close()
                moveToRelative(-0.73f, 0.68f)
                curveToRelative(0.42f, 0.46f, 1.03f, 0.71f, 1.77f, 0.71f)
                curveToRelative(0.68f, 0f, 1.29f, -0.28f, 1.72f, -0.74f)
                curveToRelative(-0.06f, 0.54f, -0.21f, 1f, -0.44f, 1.33f)
                curveToRelative(-0.29f, 0.41f, -0.7f, 0.66f, -1.28f, 0.66f)
                curveToRelative(-0.6f, 0f, -1.04f, -0.27f, -1.33f, -0.74f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.84f, 0.53f)
                curveToRelative(0.45f, 0.73f, 1.2f, 1.21f, 2.17f, 1.21f)
                curveToRelative(0.92f, 0f, 1.64f, -0.42f, 2.1f, -1.1f)
                curveToRelative(0.45f, -0.65f, 0.65f, -1.5f, 0.65f, -2.4f)
                curveToRelative(0f, -0.94f, -0.2f, -1.8f, -0.65f, -2.44f)
                arcTo(2.46f, 2.46f, 0f, false, false, 8f, 4.5f)
                arcToRelative(2.38f, 2.38f, 0f, false, false, -2.38f, 2.38f)
                curveToRelative(0f, 0.61f, 0.2f, 1.2f, 0.6f, 1.66f)
                close()
            }
        }.build()
        return _NumberCircle916!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle916: ImageVector? = null
