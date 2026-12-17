package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Seat24: ImageVector
    get() {
        if (_Seat24 != null) {
            return _Seat24!!
        }
        _Seat24 = ImageVector.Builder(
            name = "Seat24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(5.63f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -5.75f, 0.79f)
                arcToRelative(4f, 4f, 0f, false, false, -6.5f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -5.75f, -0.8f)
                verticalLineTo(6.26f)
                close()
                moveTo(14.5f, 15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(1.5f, 6f)
                horizontalLineToRelative(2.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(-8f, 0f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 21f, 3f, 20f, 3f, 18.75f)
                verticalLineTo(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _Seat24!!
    }

@Suppress("ObjectPropertyName")
private var _Seat24: ImageVector? = null
