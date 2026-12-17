package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle916: ImageVector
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
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcTo(7f, 7f, 0f, false, false, 8f, 1f)
                close()
                moveTo(6.96f, 7.86f)
                arcToRelative(1.43f, 1.43f, 0f, false, true, -0.33f, -0.99f)
                arcTo(1.38f, 1.38f, 0f, true, true, 8f, 8.25f)
                curveToRelative(-0.5f, 0f, -0.83f, -0.17f, -1.04f, -0.39f)
                close()
                moveToRelative(-0.73f, 0.68f)
                arcToRelative(2.42f, 2.42f, 0f, false, true, -0.6f, -1.66f)
                arcTo(2.38f, 2.38f, 0f, false, true, 8f, 4.5f)
                curveToRelative(0.91f, 0f, 1.63f, 0.39f, 2.1f, 1.06f)
                curveToRelative(0.45f, 0.64f, 0.65f, 1.5f, 0.65f, 2.44f)
                curveToRelative(0f, 0.9f, -0.2f, 1.75f, -0.65f, 2.4f)
                arcTo(2.46f, 2.46f, 0f, false, true, 8f, 11.5f)
                curveToRelative(-0.98f, 0f, -1.72f, -0.48f, -2.17f, -1.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.84f, -0.53f)
                curveToRelative(0.3f, 0.47f, 0.72f, 0.74f, 1.33f, 0.74f)
                curveToRelative(0.58f, 0f, 0.99f, -0.25f, 1.28f, -0.66f)
                curveToRelative(0.23f, -0.34f, 0.38f, -0.8f, 0.44f, -1.33f)
                curveToRelative(-0.43f, 0.46f, -1.04f, 0.74f, -1.72f, 0.74f)
                curveToRelative(-0.74f, 0f, -1.35f, -0.25f, -1.77f, -0.71f)
                close()
            }
        }.build()
        return _NumberCircle916!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle916: ImageVector? = null
