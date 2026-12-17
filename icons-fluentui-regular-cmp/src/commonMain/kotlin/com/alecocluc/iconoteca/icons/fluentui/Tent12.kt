package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Tent12: ImageVector
    get() {
        if (_Tent12 != null) {
            return _Tent12!!
        }
        _Tent12 = ImageVector.Builder(
            name = "Tent12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.43f, 1.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.77f, 0f)
                curveToRelative(-0.72f, 0.87f, -2.18f, 1.92f, -3.01f, 2.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.25f, 0.37f)
                lineTo(1.74f, 9f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-0.14f)
                lineTo(9.7f, 4.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.25f, -0.37f)
                arcToRelative(12.87f, 12.87f, 0f, false, true, -3.02f, -2.4f)
                close()
                moveTo(8.44f, 9f)
                curveToRelative(-0.8f, -1.15f, -1.38f, -2.3f, -1.92f, -4.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.97f, 0f)
                curveTo(4.95f, 6.94f, 4.26f, 8.12f, 3.62f, 9f)
                horizontalLineToRelative(-0.87f)
                lineToRelative(0.6f, -4.4f)
                curveToRelative(0.78f, -0.47f, 1.9f, -1.28f, 2.7f, -2.08f)
                curveToRelative(0.8f, 0.8f, 1.92f, 1.61f, 2.7f, 2.08f)
                lineToRelative(0.6f, 4.4f)
                horizontalLineToRelative(-0.9f)
                close()
                moveToRelative(-1.2f, 0f)
                horizontalLineToRelative(-2.4f)
                curveToRelative(0.4f, -0.63f, 0.81f, -1.42f, 1.2f, -2.5f)
                curveToRelative(0.35f, 1f, 0.74f, 1.77f, 1.2f, 2.5f)
                close()
            }
        }.build()
        return _Tent12!!
    }

@Suppress("ObjectPropertyName")
private var _Tent12: ImageVector? = null
