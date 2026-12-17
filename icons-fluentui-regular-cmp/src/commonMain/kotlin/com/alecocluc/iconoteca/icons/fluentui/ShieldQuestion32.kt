package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldQuestion32: ImageVector
    get() {
        if (_ShieldQuestion32 != null) {
            return _ShieldQuestion32!!
        }
        _ShieldQuestion32 = ImageVector.Builder(
            name = "ShieldQuestion32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.25f, 22.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(14f, 13f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                curveToRelative(0f, 0.73f, -0.42f, 1.2f, -1.21f, 2.01f)
                lineToRelative(-0.05f, 0.05f)
                curveToRelative(-0.72f, 0.73f, -1.74f, 1.77f, -1.74f, 3.44f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                curveToRelative(0f, -0.8f, 0.43f, -1.3f, 1.21f, -2.09f)
                lineToRelative(0.09f, -0.08f)
                curveTo(19f, 15.62f, 20f, 14.61f, 20f, 13f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                close()
                moveToRelative(2.55f, -10.83f)
                arcToRelative(1f, 1f, 0f, false, false, -1.1f, 0f)
                arcTo(25.23f, 25.23f, 0f, false, true, 3.9f, 6.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, 1f)
                verticalLineTo(16f)
                curveToRelative(0f, 3.88f, 2.12f, 7.17f, 4.7f, 9.55f)
                curveToRelative(2.57f, 2.37f, 5.74f, 3.97f, 8.12f, 4.41f)
                lineTo(16f, 30f)
                lineToRelative(0.18f, -0.04f)
                curveToRelative(2.38f, -0.44f, 5.55f, -2.04f, 8.12f, -4.41f)
                curveTo(26.88f, 23.17f, 29f, 19.88f, 29f, 16f)
                verticalLineTo(7.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, -1f)
                arcToRelative(25.23f, 25.23f, 0f, false, true, -11.55f, -4.33f)
                close()
                moveTo(5f, 16f)
                verticalLineTo(8.39f)
                arcToRelative(27.2f, 27.2f, 0f, false, false, 11f, -4.2f)
                arcToRelative(27.2f, 27.2f, 0f, false, false, 11f, 4.2f)
                verticalLineTo(16f)
                curveToRelative(0f, 3.12f, -1.71f, 5.92f, -4.06f, 8.08f)
                curveToRelative(-2.27f, 2.1f, -5f, 3.47f, -6.94f, 3.88f)
                arcToRelative(16.25f, 16.25f, 0f, false, true, -6.94f, -3.88f)
                curveTo(6.7f, 21.92f, 5f, 19.12f, 5f, 16f)
                close()
            }
        }.build()
        return _ShieldQuestion32!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldQuestion32: ImageVector? = null
