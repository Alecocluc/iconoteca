package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Reward32: ImageVector
    get() {
        if (_Reward32 != null) {
            return _Reward32!!
        }
        _Reward32 = ImageVector.Builder(
            name = "Reward32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 6.25f)
                curveTo(5f, 5.56f, 5.56f, 5f, 6.25f, 5f)
                horizontalLineTo(9f)
                verticalLineToRelative(7.07f)
                lineToRelative(-2.82f, -1.53f)
                arcTo(2.25f, 2.25f, 0f, false, true, 5f, 8.56f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(6f, 6.9f)
                verticalLineTo(5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(8.15f)
                lineToRelative(-4.88f, 2.65f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.24f, 0f)
                lineTo(11f, 13.15f)
                close()
                moveToRelative(12f, -1.08f)
                verticalLineTo(5f)
                horizontalLineToRelative(2.75f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(2.31f)
                curveToRelative(0f, 0.83f, -0.45f, 1.59f, -1.18f, 1.98f)
                lineTo(23f, 12.07f)
                close()
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(2.31f)
                curveToRelative(0f, 1.56f, 0.85f, 3f, 2.23f, 3.74f)
                lineToRelative(7.98f, 4.33f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 5.58f, 0f)
                lineToRelative(7.98f, -4.33f)
                arcTo(4.25f, 4.25f, 0f, false, false, 29f, 8.56f)
                verticalLineTo(6.25f)
                curveTo(29f, 4.45f, 27.54f, 3f, 25.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveToRelative(5.25f, 19.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
            }
        }.build()
        return _Reward32!!
    }

@Suppress("ObjectPropertyName")
private var _Reward32: ImageVector? = null
