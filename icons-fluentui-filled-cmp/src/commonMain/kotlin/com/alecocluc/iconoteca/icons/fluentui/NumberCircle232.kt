package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle232: ImageVector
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
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, -28f, 0f)
                close()
                moveToRelative(12.38f, 3.16f)
                arcToRelative(7.67f, 7.67f, 0f, false, true, 2.14f, -1.71f)
                lineToRelative(0.4f, -0.24f)
                curveToRelative(0.73f, -0.43f, 1.54f, -0.92f, 2.17f, -1.51f)
                arcToRelative(4.2f, 4.2f, 0f, false, false, 1.4f, -3.2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 16f, 8f)
                curveToRelative(-1.36f, 0f, -2.44f, 0.55f, -3.15f, 1.07f)
                arcToRelative(6.2f, 6.2f, 0f, false, false, -1.14f, 1.08f)
                arcToRelative(1f, 1f, 0f, false, false, 1.6f, 1.2f)
                arcToRelative(1.47f, 1.47f, 0f, false, true, 0.16f, -0.18f)
                curveToRelative(0.13f, -0.13f, 0.32f, -0.3f, 0.56f, -0.49f)
                arcTo(3.36f, 3.36f, 0f, false, true, 16f, 10f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                curveToRelative(0f, 0.77f, -0.29f, 1.28f, -0.78f, 1.74f)
                curveToRelative(-0.46f, 0.43f, -1.04f, 0.78f, -1.76f, 1.21f)
                lineToRelative(-0.48f, 0.29f)
                curveToRelative(-0.89f, 0.54f, -1.9f, 1.2f, -2.67f, 2.19f)
                arcTo(6.34f, 6.34f, 0f, false, false, 11.5f, 22f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5.92f)
                curveToRelative(0.14f, -0.78f, 0.43f, -1.37f, 0.8f, -1.84f)
                close()
            }
        }.build()
        return _NumberCircle232!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle232: ImageVector? = null
