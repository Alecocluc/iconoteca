package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Seat16: ImageVector
    get() {
        if (_Seat16 != null) {
            return _Seat16!!
        }
        _Seat16 = ImageVector.Builder(
            name = "Seat16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(3f)
                arcToRelative(2.49f, 2.49f, 0f, false, false, -3.62f, 0.67f)
                arcToRelative(3f, 3f, 0f, false, false, -4.76f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 7.5f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(8f, 5.5f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(1f, 4f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(9.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineTo(14f)
                close()
                moveToRelative(-6f, 0f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 14f, 2f, 13.22f, 2f, 12.25f)
                verticalLineTo(9.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                verticalLineTo(14f)
                close()
            }
        }.build()
        return _Seat16!!
    }

@Suppress("ObjectPropertyName")
private var _Seat16: ImageVector? = null
