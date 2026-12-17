package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SeatAdd20: ImageVector
    get() {
        if (_SeatAdd20 != null) {
            return _SeatAdd20!!
        }
        _SeatAdd20 = ImageVector.Builder(
            name = "SeatAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(-0.5f, 7.5f)
                curveToRelative(0.7f, 0f, 1.35f, -0.13f, 1.97f, -0.36f)
                arcTo(2f, 2f, 0f, false, true, 17f, 12f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, false, true, 0.34f, -1.12f)
                curveToRelative(0.38f, 0.08f, 0.76f, 0.12f, 1.16f, 0.12f)
                close()
                moveTo(6f, 3f)
                horizontalLineToRelative(3.6f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 0.67f, 6.01f)
                lineTo(10f, 9f)
                arcToRelative(3f, 3f, 0f, false, false, -2.5f, 1.34f)
                arcTo(3f, 3f, 0f, false, false, 3f, 9.76f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                close()
                moveToRelative(6f, 9f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(-5f, 5f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _SeatAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _SeatAdd20: ImageVector? = null
