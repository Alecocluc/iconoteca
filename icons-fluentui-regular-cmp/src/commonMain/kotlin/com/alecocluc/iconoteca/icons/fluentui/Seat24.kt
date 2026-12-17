package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Seat24: ImageVector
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
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(12.5f)
                curveTo(3f, 19.99f, 4f, 21f, 5.25f, 21f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveToRelative(13.25f, 8.63f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, -4.75f, 0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -5.5f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -4.75f, -0.7f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(5.38f)
                close()
                moveTo(14f, 14.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 5f)
                verticalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(15.5f)
                close()
                moveToRelative(-10.25f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(14.5f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(5f)
                horizontalLineTo(5.25f)
                close()
            }
        }.build()
        return _Seat24!!
    }

@Suppress("ObjectPropertyName")
private var _Seat24: ImageVector? = null
