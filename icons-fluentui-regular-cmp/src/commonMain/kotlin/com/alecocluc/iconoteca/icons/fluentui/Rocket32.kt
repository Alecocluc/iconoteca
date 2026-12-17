package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Rocket32: ImageVector
    get() {
        if (_Rocket32 != null) {
            return _Rocket32!!
        }
        _Rocket32 = ImageVector.Builder(
            name = "Rocket32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.8f, 26.8f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.4f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(1.5f, -1.5f)
                close()
                moveToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.4f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(3.5f, -3.5f)
                close()
                moveTo(25f, 2f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                verticalLineToRelative(1.65f)
                arcToRelative(11.5f, 11.5f, 0f, false, true, -3.37f, 8.13f)
                lineToRelative(-0.79f, 0.8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.6f, 5.6f)
                lineToRelative(-2.53f, 2.53f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 0f)
                lineToRelative(-1.81f, -1.82f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.25f, -0.24f)
                lineToRelative(-0.92f, -0.92f)
                lineToRelative(-0.86f, 2.59f)
                arcToRelative(1f, 1f, 0f, false, true, -1.66f, 0.39f)
                lineToRelative(-6.5f, -6.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.4f, -1.66f)
                lineToRelative(2.58f, -0.86f)
                lineToRelative(-0.92f, -0.92f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.24f, -3.25f)
                lineToRelative(-1.82f, -1.81f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                lineToRelative(2.53f, -2.52f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 5.6f, -0.61f)
                lineToRelative(0.8f, -0.8f)
                arcTo(11.5f, 11.5f, 0f, false, true, 23.35f, 2f)
                horizontalLineTo(25f)
                close()
                moveTo(3.8f, 20.8f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.4f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, -1.4f)
                lineToRelative(1.5f, -1.5f)
                close()
                moveToRelative(17.12f, 1.7f)
                lineTo(22f, 23.58f)
                lineToRelative(1.82f, -1.81f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.54f, -2.72f)
                lineToRelative(-3.44f, 3.45f)
                close()
                moveTo(8.85f, 18.94f)
                lineToRelative(4.21f, 4.2f)
                lineToRelative(0.67f, -2f)
                lineToRelative(-2.88f, -2.87f)
                lineToRelative(-2f, 0.67f)
                close()
                moveTo(23.35f, 4f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, -6.72f, 2.78f)
                lineToRelative(-6.86f, 6.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(7.88f, 7.88f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(6.87f, -6.86f)
                arcTo(9.5f, 9.5f, 0f, false, false, 28f, 8.65f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-1.65f)
                close()
                moveTo(20.5f, 8f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -7f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(-7.55f, -2.37f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.72f, 0.55f)
                lineTo(8.41f, 10f)
                lineToRelative(1.1f, 1.09f)
                lineToRelative(3.44f, -3.46f)
                close()
            }
        }.build()
        return _Rocket32!!
    }

@Suppress("ObjectPropertyName")
private var _Rocket32: ImageVector? = null
