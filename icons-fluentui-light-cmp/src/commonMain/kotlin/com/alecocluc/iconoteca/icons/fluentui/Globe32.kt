package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Globe32: ImageVector
    get() {
        if (_Globe32 != null) {
            return _Globe32!!
        }
        _Globe32 = ImageVector.Builder(
            name = "Globe32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, true, 0f, 28f)
                arcToRelative(14f, 14f, 0f, false, true, 0f, -28f)
                close()
                moveToRelative(-4.6f, 19f)
                curveToRelative(0.27f, 1.65f, 0.67f, 3.13f, 1.17f, 4.36f)
                arcToRelative(8.69f, 8.69f, 0f, false, false, 1.65f, 2.73f)
                curveToRelative(0.6f, 0.62f, 1.2f, 0.91f, 1.78f, 0.91f)
                curveToRelative(0.58f, 0f, 1.18f, -0.29f, 1.78f, -0.9f)
                arcToRelative(8.69f, 8.69f, 0f, false, false, 1.65f, -2.74f)
                curveToRelative(0.5f, -1.23f, 0.9f, -2.7f, 1.17f, -4.36f)
                horizontalLineToRelative(-9.2f)
                close()
                moveTo(4f, 21f)
                arcToRelative(13.02f, 13.02f, 0f, false, false, 9.47f, 7.75f)
                arcToRelative(9.73f, 9.73f, 0f, false, true, -1.82f, -3.02f)
                arcTo(21.8f, 21.8f, 0f, false, true, 10.38f, 21f)
                horizontalLineTo(4f)
                close()
                moveToRelative(17.62f, 0f)
                arcToRelative(21.8f, 21.8f, 0f, false, true, -1.27f, 4.73f)
                arcToRelative(9.73f, 9.73f, 0f, false, true, -1.82f, 3.02f)
                curveToRelative(4.3f, -0.84f, 7.83f, -3.8f, 9.47f, -7.75f)
                horizontalLineToRelative(-6.38f)
                close()
                moveToRelative(-18f, -9f)
                arcToRelative(13f, 13f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(6.62f)
                arcToRelative(32.59f, 32.59f, 0f, false, true, 0f, -8f)
                horizontalLineTo(3.63f)
                close()
                moveToRelative(7.63f, 0f)
                arcToRelative(31.49f, 31.49f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(9.5f)
                arcToRelative(31.49f, 31.49f, 0f, false, false, 0f, -8f)
                horizontalLineToRelative(-9.5f)
                close()
                moveToRelative(10.5f, 0f)
                arcToRelative(32.59f, 32.59f, 0f, false, true, 0f, 8f)
                horizontalLineToRelative(6.62f)
                arcToRelative(12.99f, 12.99f, 0f, false, false, 0f, -8f)
                horizontalLineToRelative(-6.61f)
                close()
                moveToRelative(-8.28f, -8.75f)
                curveTo(9.17f, 4.09f, 5.64f, 7.05f, 4f, 11f)
                horizontalLineToRelative(6.38f)
                curveToRelative(0.29f, -1.78f, 0.72f, -3.39f, 1.27f, -4.73f)
                arcToRelative(9.74f, 9.74f, 0f, false, true, 1.82f, -3.02f)
                close()
                moveTo(16f, 3f)
                curveToRelative(-0.58f, 0f, -1.18f, 0.29f, -1.78f, 0.9f)
                arcToRelative(8.69f, 8.69f, 0f, false, false, -1.65f, 2.74f)
                curveToRelative(-0.5f, 1.23f, -0.9f, 2.7f, -1.17f, 4.36f)
                horizontalLineToRelative(9.2f)
                arcToRelative(20.62f, 20.62f, 0f, false, false, -1.17f, -4.36f)
                arcToRelative(8.69f, 8.69f, 0f, false, false, -1.65f, -2.73f)
                curveTo(17.18f, 3.29f, 16.58f, 3f, 16f, 3f)
                close()
                moveToRelative(2.53f, 0.25f)
                curveToRelative(0.7f, 0.74f, 1.32f, 1.78f, 1.82f, 3.02f)
                curveToRelative(0.55f, 1.34f, 0.98f, 2.95f, 1.27f, 4.73f)
                horizontalLineTo(28f)
                arcToRelative(13.02f, 13.02f, 0f, false, false, -9.47f, -7.75f)
                close()
            }
        }.build()
        return _Globe32!!
    }

@Suppress("ObjectPropertyName")
private var _Globe32: ImageVector? = null
