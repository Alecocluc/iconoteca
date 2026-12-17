package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Reward32: ImageVector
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
                moveTo(11f, 5f)
                verticalLineToRelative(8.15f)
                lineToRelative(4.88f, 2.65f)
                curveToRelative(0.08f, 0.04f, 0.16f, 0.04f, 0.24f, 0f)
                lineTo(21f, 13.15f)
                verticalLineTo(5f)
                horizontalLineTo(11f)
                close()
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(19.5f)
                curveTo(27.55f, 3f, 29f, 4.46f, 29f, 6.25f)
                verticalLineToRelative(2.31f)
                curveToRelative(0f, 1.56f, -0.85f, 3f, -2.23f, 3.74f)
                lineToRelative(-7.98f, 4.33f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -5.58f, 0f)
                lineTo(5.23f, 12.3f)
                arcTo(4.25f, 4.25f, 0f, false, true, 3f, 8.56f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(8.5f, 16.25f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
            }
        }.build()
        return _Reward32!!
    }

@Suppress("ObjectPropertyName")
private var _Reward32: ImageVector? = null
