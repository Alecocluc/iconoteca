package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle220: ImageVector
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
                moveTo(3f, 10f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                close()
                moveToRelative(7f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(8.4f, 7.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.6f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0.18f, -0.2f)
                curveToRelative(0.1f, -0.11f, 0.26f, -0.26f, 0.46f, -0.4f)
                curveToRelative(0.4f, -0.3f, 1f, -0.6f, 1.76f, -0.6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12.5f, 8f)
                curveToRelative(0f, 0.79f, -0.33f, 1.35f, -0.78f, 1.78f)
                curveToRelative(-0.35f, 0.34f, -0.8f, 0.62f, -1.22f, 0.87f)
                lineToRelative(-0.23f, 0.15f)
                curveToRelative(-0.5f, 0.3f, -0.93f, 0.61f, -1.25f, 1.02f)
                curveToRelative(-0.23f, 0.3f, -0.41f, 0.68f, -0.49f, 1.18f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                curveToRelative(0f, -0.98f, 0.28f, -1.72f, 0.73f, -2.29f)
                curveToRelative(0.43f, -0.56f, 1f, -0.94f, 1.5f, -1.26f)
                lineToRelative(0.27f, -0.17f)
                curveToRelative(0.42f, -0.25f, 0.76f, -0.46f, 1.03f, -0.72f)
                curveToRelative(0.3f, -0.28f, 0.47f, -0.6f, 0.47f, -1.06f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                arcToRelative(2f, 2f, 0f, false, false, -1.17f, 0.4f)
                arcToRelative(2.47f, 2.47f, 0f, false, false, -0.43f, 0.4f)
                close()
            }
        }.build()
        return _NumberCircle220!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle220: ImageVector? = null
