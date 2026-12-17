package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Dock24: ImageVector
    get() {
        if (_Dock24 != null) {
            return _Dock24!!
        }
        _Dock24 = ImageVector.Builder(
            name = "Dock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.8f, 10f)
                horizontalLineToRelative(4.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.49f)
                horizontalLineTo(4.8f)
                curveToRelative(-0.68f, 0f, -1.2f, 0.46f, -1.27f, 1f)
                verticalLineToRelative(0.12f)
                lineToRelative(-0.03f, 4.78f)
                curveToRelative(0f, 0.56f, 0.49f, 1.04f, 1.14f, 1.1f)
                horizontalLineTo(19.23f)
                curveToRelative(0.67f, 0f, 1.2f, -0.44f, 1.26f, -1f)
                lineToRelative(0.01f, -0.1f)
                lineToRelative(0.02f, -4.78f)
                curveToRelative(0f, -0.56f, -0.49f, -1.05f, -1.14f, -1.1f)
                lineToRelative(-0.13f, -0.01f)
                horizontalLineToRelative(-4.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(4.8f)
                arcToRelative(2.7f, 2.7f, 0f, false, true, 2.77f, 2.44f)
                verticalLineToRelative(0.17f)
                lineTo(22f, 17.39f)
                curveToRelative(0f, 1.4f, -1.16f, 2.52f, -2.6f, 2.6f)
                horizontalLineTo(4.77f)
                arcToRelative(2.7f, 2.7f, 0f, false, true, -2.76f, -2.44f)
                lineTo(2f, 17.38f)
                lineToRelative(0.02f, -4.77f)
                curveToRelative(0f, -1.4f, 1.16f, -2.52f, 2.6f, -2.6f)
                lineToRelative(0.17f, -0.01f)
                horizontalLineToRelative(4.7f)
                horizontalLineToRelative(-4.7f)
                close()
                moveToRelative(7.65f, -6.85f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(3.93f, 3.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 1.14f)
                lineToRelative(-0.09f, -0.07f)
                lineToRelative(-2.65f, -2.66f)
                verticalLineToRelative(9.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(5.57f)
                lineTo(8.61f, 8.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.09f, -0.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.09f)
                lineToRelative(3.93f, -3.92f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                close()
            }
        }.build()
        return _Dock24!!
    }

@Suppress("ObjectPropertyName")
private var _Dock24: ImageVector? = null
