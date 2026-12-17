package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SeatMultipleStadium16: ImageVector
    get() {
        if (_SeatMultipleStadium16 != null) {
            return _SeatMultipleStadium16!!
        }
        _SeatMultipleStadium16 = ImageVector.Builder(
            name = "SeatMultipleStadium16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2f)
                close()
                moveTo(3f, 7f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2.27f)
                curveToRelative(-0.3f, -0.17f, -0.64f, -0.27f, -1f, -0.27f)
                horizontalLineTo(2f)
                curveToRelative(-0.36f, 0f, -0.7f, 0.1f, -1f, 0.27f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(5f, 0f)
                curveToRelative(1.09f, 0f, 2f, 0.92f, 2f, 2f)
                verticalLineToRelative(2.27f)
                curveToRelative(-0.3f, -0.17f, -0.64f, -0.27f, -1f, -0.27f)
                horizontalLineTo(7f)
                curveToRelative(-0.36f, 0f, -0.7f, 0.1f, -1f, 0.27f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.09f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2.27f)
                curveToRelative(-0.3f, -0.17f, -0.64f, -0.27f, -1f, -0.27f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.36f, 0f, -0.7f, 0.1f, -1f, 0.27f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveTo(5.25f, 2f)
                curveTo(6.49f, 2f, 7.5f, 3f, 7.5f, 4.25f)
                verticalLineToRelative(1.8f)
                arcToRelative(3f, 3f, 0f, false, false, -2f, 1.3f)
                arcTo(3f, 3f, 0f, false, false, 3f, 6f)
                verticalLineTo(4.25f)
                curveTo(3f, 3.01f, 4f, 2f, 5.25f, 2f)
                close()
                moveToRelative(5.5f, 0f)
                curveTo(11.99f, 2f, 13f, 3f, 13f, 4.25f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -2.5f, 1.34f)
                arcToRelative(3f, 3f, 0f, false, false, -2f, -1.3f)
                verticalLineTo(4.25f)
                curveTo(8.5f, 3.01f, 9.5f, 2f, 10.75f, 2f)
                close()
            }
        }.build()
        return _SeatMultipleStadium16!!
    }

@Suppress("ObjectPropertyName")
private var _SeatMultipleStadium16: ImageVector? = null
