package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Reward20: ImageVector
    get() {
        if (_Reward20 != null) {
            return _Reward20!!
        }
        _Reward20 = ImageVector.Builder(
            name = "Reward20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.53f, 3f)
                curveToRelative(0.82f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1.4f)
                curveToRelative(0f, 0.93f, -0.53f, 1.8f, -1.37f, 2.22f)
                lineToRelative(-4.19f, 2.14f)
                arcToRelative(3.54f, 3.54f, 0f, true, true, -2.92f, 0f)
                lineTo(4.36f, 8.12f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.35f, -2.04f)
                lineTo(3f, 5.9f)
                verticalLineTo(4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(11.03f)
                close()
                moveTo(10f, 10.95f)
                arcToRelative(2.54f, 2.54f, 0f, true, false, 0f, 5.07f)
                arcToRelative(2.54f, 2.54f, 0f, false, false, 0f, -5.07f)
                close()
                moveTo(12.61f, 4f)
                horizontalLineToRelative(-5.2f)
                verticalLineToRelative(4.55f)
                lineToRelative(2.38f, 1.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, 0f)
                lineToRelative(2.38f, -1.22f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _Reward20!!
    }

@Suppress("ObjectPropertyName")
private var _Reward20: ImageVector? = null
