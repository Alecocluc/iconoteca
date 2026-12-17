package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SeatAdd24: ImageVector
    get() {
        if (_SeatAdd24 != null) {
            return _SeatAdd24!!
        }
        _SeatAdd24 = ImageVector.Builder(
            name = "SeatAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(18f, 7f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(17f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(18f)
                close()
                moveToRelative(1.47f, 5.7f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -2.45f, 0.28f)
                arcTo(2.5f, 2.5f, 0f, false, false, 16f, 15f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.53f, -2.3f)
                close()
                moveTo(12.02f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(5.63f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, 5.75f, 0.79f)
                arcToRelative(4f, 4f, 0f, false, true, 4.16f, -1.57f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, -0.89f, -8.1f)
                close()
                moveTo(12f, 12.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                close()
                moveTo(8f, 21f)
                verticalLineToRelative(-6f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineToRelative(3.75f)
                curveTo(3f, 19.99f, 4f, 21f, 5.25f, 21f)
                horizontalLineTo(8f)
                close()
            }
        }.build()
        return _SeatAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _SeatAdd24: ImageVector? = null
