package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Airplane20: ImageVector
    get() {
        if (_Airplane20 != null) {
            return _Airplane20!!
        }
        _Airplane20 = ImageVector.Builder(
            name = "Airplane20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2f)
                curveToRelative(0.6f, 0f, 1.16f, 0.36f, 1.4f, 0.92f)
                lineToRelative(2.37f, 5.4f)
                lineToRelative(3.23f, -0.2f)
                arcToRelative(1.88f, 1.88f, 0f, false, true, 2f, 1.76f)
                verticalLineTo(10f)
                curveToRelative(0f, 1.04f, -0.84f, 1.88f, -1.88f, 1.88f)
                horizontalLineTo(16f)
                lineToRelative(-3.23f, -0.2f)
                lineToRelative(-2.37f, 5.4f)
                curveToRelative(-0.24f, 0.56f, -0.8f, 0.92f, -1.4f, 0.92f)
                arcToRelative(0.88f, 0.88f, 0f, false, true, -0.88f, -0.88f)
                verticalLineToRelative(-0.06f)
                lineToRelative(0.7f, -5.63f)
                lineToRelative(-2.46f, -0.16f)
                lineToRelative(-1.14f, 2.28f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -0.72f, 0.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-2.38f)
                lineToRelative(-1.06f, -0.06f)
                arcToRelative(1f, 1f, 0f, false, true, -0.94f, -1f)
                verticalLineToRelative(-0.12f)
                arcToRelative(1f, 1f, 0f, false, true, 0.94f, -1f)
                lineTo(4f, 8.88f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                curveToRelative(0.3f, 0f, 0.59f, 0.17f, 0.72f, 0.45f)
                lineToRelative(1.14f, 2.28f)
                lineToRelative(2.46f, -0.16f)
                lineTo(8.12f, 3f)
                arcTo(0.88f, 0.88f, 0f, false, true, 9f, 2f)
                close()
            }
        }.build()
        return _Airplane20!!
    }

@Suppress("ObjectPropertyName")
private var _Airplane20: ImageVector? = null
