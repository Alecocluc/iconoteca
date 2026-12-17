package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SeatMultipleStadium20: ImageVector
    get() {
        if (_SeatMultipleStadium20 != null) {
            return _SeatMultipleStadium20!!
        }
        _SeatMultipleStadium20 = ImageVector.Builder(
            name = "SeatMultipleStadium20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 14f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-12f, -5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 11.5f)
                verticalLineToRelative(2f)
                curveToRelative(-0.42f, -0.31f, -0.94f, -0.5f, -1.5f, -0.5f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.56f, 0f, -1.08f, 0.19f, -1.5f, 0.5f)
                verticalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 9f)
                close()
                moveTo(10f, 9f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2.5f)
                curveToRelative(-0.42f, -0.31f, -0.94f, -0.5f, -1.5f, -0.5f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.56f, 0f, -1.08f, 0.19f, -1.5f, 0.5f)
                verticalLineTo(11f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(5.5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(2f)
                curveToRelative(-0.42f, -0.31f, -0.94f, -0.5f, -1.5f, -0.5f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.56f, 0f, -1.08f, 0.19f, -1.5f, 0.5f)
                verticalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15.5f, 9f)
                close()
                moveTo(7.25f, 3f)
                curveTo(8.49f, 3f, 9.5f, 4f, 9.5f, 5.25f)
                verticalLineToRelative(2.8f)
                arcToRelative(2.97f, 2.97f, 0f, false, false, -2.11f, 1.47f)
                arcTo(3.52f, 3.52f, 0f, false, false, 5f, 8.04f)
                verticalLineTo(5.25f)
                curveTo(5f, 4.01f, 6f, 3f, 7.25f, 3f)
                close()
                moveToRelative(5.5f, 0f)
                curveTo(13.99f, 3f, 15f, 4f, 15f, 5.25f)
                verticalLineToRelative(2.79f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, -2.4f, 1.48f)
                arcToRelative(3.06f, 3.06f, 0f, false, false, -2.1f, -1.48f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                close()
            }
        }.build()
        return _SeatMultipleStadium20!!
    }

@Suppress("ObjectPropertyName")
private var _SeatMultipleStadium20: ImageVector? = null
