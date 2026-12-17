package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Rocket16: ImageVector
    get() {
        if (_Rocket16 != null) {
            return _Rocket16!!
        }
        _Rocket16 = ImageVector.Builder(
            name = "Rocket16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.15f, 12.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1f, -1f)
                close()
                moveToRelative(-1.5f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(1.5f, -1.5f)
                close()
                moveTo(12.5f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 3.5f)
                verticalLineToRelative(0.43f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -1.61f, 3.89f)
                lineToRelative(-0.51f, 0.5f)
                curveToRelative(0.5f, 0.95f, 0.36f, 2.15f, -0.44f, 2.95f)
                lineToRelative(-1.09f, 1.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-0.95f, -0.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.76f, -0.26f)
                lineToRelative(-0.36f, -0.37f)
                lineToRelative(-0.66f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.77f, 0.07f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.07f, -0.77f)
                lineToRelative(1f, -0.66f)
                lineToRelative(-0.37f, -0.36f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4.6f, 6.3f)
                lineToRelative(-0.94f, -0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.08f, -1.09f)
                curveToRelative(0.8f, -0.8f, 2f, -0.94f, 2.94f, -0.44f)
                lineToRelative(0.51f, -0.5f)
                arcTo(5.5f, 5.5f, 0f, false, true, 12.08f, 1f)
                horizontalLineToRelative(0.42f)
                close()
                moveToRelative(-9.85f, 9.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(1f, -1f)
                close()
                moveTo(12.07f, 2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 8.9f, 3.32f)
                lineTo(5.56f, 6.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(3.09f, 3.09f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3.33f, -3.33f)
                arcTo(4.5f, 4.5f, 0f, false, false, 14f, 3.93f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-0.43f)
                close()
                moveTo(10f, 4.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, 3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -3.5f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
            }
        }.build()
        return _Rocket16!!
    }

@Suppress("ObjectPropertyName")
private var _Rocket16: ImageVector? = null
