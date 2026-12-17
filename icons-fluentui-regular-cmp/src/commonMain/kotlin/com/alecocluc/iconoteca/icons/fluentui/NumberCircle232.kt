package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle232: ImageVector
    get() {
        if (_NumberCircle232 != null) {
            return _NumberCircle232!!
        }
        _NumberCircle232 = ImageVector.Builder(
            name = "NumberCircle232",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 16f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, 28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                close()
                moveToRelative(-1.62f, 17.16f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -0.8f, 1.84f)
                horizontalLineToRelative(5.92f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                curveToRelative(0f, -1.74f, 0.5f, -3.05f, 1.3f, -4.07f)
                arcToRelative(9.58f, 9.58f, 0f, false, true, 2.68f, -2.2f)
                lineToRelative(0.48f, -0.28f)
                curveToRelative(0.72f, -0.43f, 1.3f, -0.78f, 1.76f, -1.21f)
                curveToRelative(0.5f, -0.46f, 0.78f, -0.97f, 0.78f, -1.74f)
                arcTo(2.5f, 2.5f, 0f, false, false, 16f, 10f)
                curveToRelative(-0.82f, 0f, -1.49f, 0.33f, -1.98f, 0.68f)
                arcToRelative(4.19f, 4.19f, 0f, false, false, -0.72f, 0.67f)
                arcToRelative(1f, 1f, 0f, false, true, -1.6f, -1.2f)
                arcToRelative(2.83f, 2.83f, 0f, false, true, 0.32f, -0.36f)
                curveToRelative(0.19f, -0.2f, 0.46f, -0.46f, 0.82f, -0.72f)
                arcTo(5.36f, 5.36f, 0f, false, true, 16f, 8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                arcToRelative(4.2f, 4.2f, 0f, false, true, -1.4f, 3.2f)
                curveToRelative(-0.64f, 0.6f, -1.45f, 1.08f, -2.18f, 1.5f)
                lineToRelative(-0.4f, 0.25f)
                arcToRelative(7.67f, 7.67f, 0f, false, false, -2.14f, 1.71f)
                close()
            }
        }.build()
        return _NumberCircle232!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle232: ImageVector? = null
