package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle220: ImageVector
    get() {
        if (_NumberCircle220 != null) {
            return _NumberCircle220!!
        }
        _NumberCircle220 = ImageVector.Builder(
            name = "NumberCircle220",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(6.4f, -2.7f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, 0.1f, -0.11f)
                curveToRelative(0.07f, -0.08f, 0.18f, -0.18f, 0.33f, -0.29f)
                arcTo(2f, 2f, 0f, false, true, 10f, 6.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                curveToRelative(0f, 0.46f, -0.17f, 0.78f, -0.47f, 1.06f)
                curveToRelative(-0.27f, 0.26f, -0.61f, 0.47f, -1.03f, 0.72f)
                lineToRelative(-0.27f, 0.17f)
                curveToRelative(-0.5f, 0.32f, -1.07f, 0.7f, -1.5f, 1.26f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, -0.73f, 2.29f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8.53f)
                curveToRelative(0.08f, -0.5f, 0.26f, -0.88f, 0.49f, -1.18f)
                curveToRelative(0.32f, -0.4f, 0.75f, -0.71f, 1.25f, -1.02f)
                lineToRelative(0.23f, -0.15f)
                curveToRelative(0.41f, -0.25f, 0.87f, -0.53f, 1.22f, -0.87f)
                curveToRelative(0.45f, -0.43f, 0.78f, -1f, 0.78f, -1.78f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10f, 5.5f)
                curveToRelative(-0.76f, 0f, -1.36f, 0.3f, -1.76f, 0.6f)
                arcToRelative(3.47f, 3.47f, 0f, false, false, -0.64f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.8f, 0.6f)
                close()
            }
        }.build()
        return _NumberCircle220!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle220: ImageVector? = null
