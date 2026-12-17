package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Globe32: ImageVector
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
                moveTo(11f, 16f)
                curveToRelative(0f, -1.4f, 0.08f, -2.73f, 0.22f, -4f)
                horizontalLineToRelative(9.56f)
                arcToRelative(35.48f, 35.48f, 0f, false, true, 0f, 8f)
                horizontalLineToRelative(-9.56f)
                curveToRelative(-0.14f, -1.27f, -0.22f, -2.6f, -0.22f, -4f)
                close()
                moveToRelative(-1.79f, 4f)
                arcToRelative(37.62f, 37.62f, 0f, false, true, 0f, -8f)
                horizontalLineTo(2.58f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(6.63f)
                close()
                moveToRelative(-5.86f, 2f)
                horizontalLineToRelative(6.13f)
                curveToRelative(0.32f, 1.86f, 0.78f, 3.55f, 1.35f, 4.98f)
                curveToRelative(0.37f, 0.92f, 0.8f, 1.76f, 1.27f, 2.47f)
                arcTo(14.04f, 14.04f, 0f, false, true, 3.35f, 22f)
                close()
                moveToRelative(8.16f, 0f)
                horizontalLineToRelative(8.98f)
                curveToRelative(-0.3f, 1.6f, -0.7f, 3.03f, -1.18f, 4.24f)
                arcToRelative(9.26f, 9.26f, 0f, false, true, -1.7f, 2.9f)
                curveToRelative(-0.6f, 0.63f, -1.15f, 0.86f, -1.61f, 0.86f)
                curveToRelative(-0.46f, 0f, -1f, -0.23f, -1.6f, -0.87f)
                arcToRelative(9.26f, 9.26f, 0f, false, true, -1.71f, -2.9f)
                curveToRelative(-0.49f, -1.2f, -0.89f, -2.63f, -1.18f, -4.23f)
                close()
                moveToRelative(11f, 0f)
                arcToRelative(24.56f, 24.56f, 0f, false, true, -1.34f, 4.98f)
                curveToRelative(-0.37f, 0.92f, -0.8f, 1.76f, -1.27f, 2.47f)
                arcTo(14.04f, 14.04f, 0f, false, false, 28.65f, 22f)
                horizontalLineToRelative(-6.13f)
                close()
                moveToRelative(6.91f, -2f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -8f)
                horizontalLineToRelative(-6.63f)
                arcToRelative(37.61f, 37.61f, 0f, false, true, 0f, 8f)
                horizontalLineToRelative(6.63f)
                close()
                moveTo(19.32f, 5.76f)
                curveToRelative(0.48f, 1.2f, 0.88f, 2.64f, 1.17f, 4.24f)
                horizontalLineTo(11.5f)
                curveToRelative(0.3f, -1.6f, 0.7f, -3.03f, 1.18f, -4.24f)
                arcToRelative(9.26f, 9.26f, 0f, false, true, 1.7f, -2.9f)
                curveTo(15f, 2.24f, 15.53f, 2f, 16f, 2f)
                horizontalLineTo(16f)
                curveToRelative(0.47f, 0f, 1.01f, 0.23f, 1.6f, 0.87f)
                curveToRelative(0.61f, 0.63f, 1.2f, 1.6f, 1.71f, 2.9f)
                close()
                moveToRelative(3.2f, 4.24f)
                horizontalLineToRelative(6.13f)
                arcToRelative(14.04f, 14.04f, 0f, false, false, -8.75f, -7.45f)
                curveToRelative(0.48f, 0.71f, 0.9f, 1.55f, 1.27f, 2.47f)
                arcTo(24.56f, 24.56f, 0f, false, true, 22.52f, 10f)
                close()
                moveTo(3.35f, 10f)
                horizontalLineToRelative(6.13f)
                curveToRelative(0.32f, -1.86f, 0.78f, -3.55f, 1.35f, -4.98f)
                curveToRelative(0.37f, -0.92f, 0.8f, -1.76f, 1.27f, -2.47f)
                arcTo(14.04f, 14.04f, 0f, false, false, 3.35f, 10f)
                close()
            }
        }.build()
        return _Globe32!!
    }

@Suppress("ObjectPropertyName")
private var _Globe32: ImageVector? = null
