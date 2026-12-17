package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SeatAdd24: ImageVector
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
                moveToRelative(1.5f, 7.5f)
                arcToRelative(2f, 2f, 0f, false, false, -0.81f, -1.6f)
                arcToRelative(6.46f, 6.46f, 0f, false, false, 2.31f, -0.92f)
                verticalLineToRelative(6.77f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 21f, 3f, 20f, 3f, 18.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(5.77f)
                curveToRelative(-0.3f, 0.46f, -0.53f, 0.97f, -0.7f, 1.5f)
                horizontalLineTo(6.24f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(5.38f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, 4.75f, 0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.68f, -1.2f)
                curveToRelative(0.91f, 0.89f, 2.08f, 1.52f, 3.38f, 1.76f)
                arcToRelative(2f, 2f, 0f, false, false, -0.81f, 1.61f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(3.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(14.5f)
                close()
                moveToRelative(-5.5f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(-8.75f, 5f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                close()
            }
        }.build()
        return _SeatAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _SeatAdd24: ImageVector? = null
