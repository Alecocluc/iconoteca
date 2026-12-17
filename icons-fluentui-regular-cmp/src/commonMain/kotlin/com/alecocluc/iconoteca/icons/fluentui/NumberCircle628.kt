package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle628: ImageVector
    get() {
        if (_NumberCircle628 != null) {
            return _NumberCircle628!!
        }
        _NumberCircle628 = ImageVector.Builder(
            name = "NumberCircle628",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3.5f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, 0f, 21f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, 0f, -21f)
                close()
                moveTo(2f, 14f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(12f, -0.5f)
                curveToRelative(0.98f, 0f, 1.72f, 0.35f, 2.21f, 0.86f)
                curveToRelative(0.5f, 0.53f, 0.79f, 1.27f, 0.79f, 2.14f)
                arcToRelative(3f, 3f, 0f, true, true, -3f, -3f)
                close()
                moveToRelative(-3.75f, 0.51f)
                verticalLineTo(14f)
                curveToRelative(0f, -1.63f, 0.36f, -3.03f, 1f, -4f)
                arcTo(3.14f, 3.14f, 0f, false, true, 14f, 8.5f)
                curveToRelative(1.3f, 0f, 2.23f, 0.62f, 2.86f, 1.67f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.28f, -0.78f)
                arcTo(4.67f, 4.67f, 0f, false, false, 14f, 7f)
                curveToRelative(-1.77f, 0f, -3.12f, 0.84f, -4f, 2.17f)
                arcTo(8.8f, 8.8f, 0f, false, false, 8.75f, 14f)
                curveToRelative(0f, 1.8f, 0.32f, 3.52f, 1.15f, 4.82f)
                arcTo(4.6f, 4.6f, 0f, false, false, 14f, 21f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                curveToRelative(0f, -1.2f, -0.41f, -2.33f, -1.2f, -3.17f)
                arcTo(4.44f, 4.44f, 0f, false, false, 14f, 12f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -3.75f, 2.01f)
                close()
            }
        }.build()
        return _NumberCircle628!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle628: ImageVector? = null
