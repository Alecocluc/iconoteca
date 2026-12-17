package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SeatAdd16: ImageVector
    get() {
        if (_SeatAdd16 != null) {
            return _SeatAdd16!!
        }
        _SeatAdd16 = ImageVector.Builder(
            name = "SeatAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(4f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(12f)
                verticalLineTo(2.5f)
                close()
                moveToRelative(-0.5f, 7.5f)
                curveToRelative(0.9f, 0f, 1.75f, -0.22f, 2.5f, -0.6f)
                verticalLineToRelative(2.85f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(11f)
                verticalLineTo(9.98f)
                lineToRelative(0.5f, 0.02f)
                close()
                moveToRelative(-1.51f, -0.21f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -2.64f, -1.68f)
                arcTo(2f, 2f, 0f, false, false, 6f, 10f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                lineToRelative(-0.01f, -0.21f)
                close()
                moveTo(4.5f, 2f)
                horizontalLineToRelative(2.1f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 0.15f, 5.27f)
                curveToRelative(-0.45f, 0.2f, -0.83f, 0.52f, -1.13f, 0.9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 7.5f)
                verticalLineToRelative(-3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                close()
                moveTo(5f, 14f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 14f, 2f, 13.22f, 2f, 12.25f)
                verticalLineTo(9.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                verticalLineTo(14f)
                close()
            }
        }.build()
        return _SeatAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _SeatAdd16: ImageVector? = null
