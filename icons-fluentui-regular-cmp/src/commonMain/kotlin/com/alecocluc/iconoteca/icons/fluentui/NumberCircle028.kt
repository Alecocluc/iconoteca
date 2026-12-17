package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle028: ImageVector
    get() {
        if (_NumberCircle028 != null) {
            return _NumberCircle028!!
        }
        _NumberCircle028 = ImageVector.Builder(
            name = "NumberCircle028",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.5f, 14f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, -21f, 0f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 21f, 0f)
                close()
                moveTo(14f, 26f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(-3f, -12f)
                curveToRelative(0f, -1.68f, 0.23f, -3.1f, 0.74f, -4.07f)
                curveToRelative(0.24f, -0.48f, 0.54f, -0.83f, 0.9f, -1.06f)
                curveToRelative(0.35f, -0.23f, 0.79f, -0.37f, 1.36f, -0.37f)
                curveToRelative(0.57f, 0f, 1.01f, 0.14f, 1.36f, 0.37f)
                curveToRelative(0.36f, 0.23f, 0.66f, 0.58f, 0.9f, 1.06f)
                curveToRelative(0.5f, 0.97f, 0.74f, 2.39f, 0.74f, 4.07f)
                arcToRelative(9.2f, 9.2f, 0f, false, true, -0.74f, 4.07f)
                curveToRelative(-0.24f, 0.48f, -0.54f, 0.83f, -0.9f, 1.06f)
                curveToRelative(-0.35f, 0.23f, -0.79f, 0.37f, -1.36f, 0.37f)
                curveToRelative(-0.57f, 0f, -1.01f, -0.14f, -1.36f, -0.37f)
                arcToRelative(2.71f, 2.71f, 0f, false, true, -0.9f, -1.06f)
                arcTo(9.2f, 9.2f, 0f, false, true, 11f, 14f)
                close()
                moveToRelative(3f, -7f)
                curveToRelative(-0.83f, 0f, -1.57f, 0.2f, -2.18f, 0.61f)
                arcToRelative(4.2f, 4.2f, 0f, false, false, -1.42f, 1.63f)
                curveToRelative(-0.66f, 1.28f, -0.9f, 2.99f, -0.9f, 4.76f)
                curveToRelative(0f, 1.77f, 0.24f, 3.48f, 0.9f, 4.76f)
                curveToRelative(0.34f, 0.66f, 0.8f, 1.23f, 1.42f, 1.63f)
                curveToRelative(0.61f, 0.4f, 1.35f, 0.61f, 2.18f, 0.61f)
                curveToRelative(0.83f, 0f, 1.57f, -0.2f, 2.18f, -0.61f)
                arcToRelative(4.2f, 4.2f, 0f, false, false, 1.42f, -1.63f)
                curveToRelative(0.66f, -1.28f, 0.9f, -2.99f, 0.9f, -4.76f)
                curveToRelative(0f, -1.77f, -0.24f, -3.48f, -0.9f, -4.76f)
                arcToRelative(4.2f, 4.2f, 0f, false, false, -1.42f, -1.63f)
                arcTo(3.91f, 3.91f, 0f, false, false, 14f, 7f)
                close()
            }
        }.build()
        return _NumberCircle028!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle028: ImageVector? = null
