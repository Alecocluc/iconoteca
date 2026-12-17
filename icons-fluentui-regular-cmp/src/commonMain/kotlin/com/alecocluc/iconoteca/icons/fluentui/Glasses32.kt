package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Glasses32: ImageVector
    get() {
        if (_Glasses32 != null) {
            return _Glasses32!!
        }
        _Glasses32 = ImageVector.Builder(
            name = "Glasses32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.01f, 8.52f)
                curveToRelative(0.29f, -0.33f, 0.7f, -0.52f, 1.14f, -0.52f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-1.85f)
                curveToRelative(-1.02f, 0f, -2f, 0.45f, -2.66f, 1.22f)
                lineToRelative(-4.65f, 5.43f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2f, 14.92f)
                verticalLineToRelative(4.58f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 24f)
                horizontalLineToRelative(4f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, 4.5f)
                horizontalLineToRelative(4f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-4.58f)
                curveToRelative(0f, -0.83f, -0.3f, -1.64f, -0.84f, -2.27f)
                lineTo(24.5f, 7.22f)
                arcTo(3.5f, 3.5f, 0f, false, false, 21.85f, 6f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1.85f)
                curveToRelative(0.44f, 0f, 0.85f, 0.2f, 1.14f, 0.52f)
                lineTo(25.97f, 12f)
                horizontalLineTo(20.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.46f, 3f)
                horizontalLineToRelative(-2.08f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.46f, -3f)
                horizontalLineTo(6.03f)
                lineToRelative(2.98f, -3.48f)
                close()
                moveTo(28f, 15.5f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
                moveToRelative(-15f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 19.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _Glasses32!!
    }

@Suppress("ObjectPropertyName")
private var _Glasses32: ImageVector? = null
