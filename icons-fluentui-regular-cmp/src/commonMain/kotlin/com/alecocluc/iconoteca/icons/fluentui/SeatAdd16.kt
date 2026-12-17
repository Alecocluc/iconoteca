package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SeatAdd16: ImageVector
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
                moveToRelative(1f, 7.3f)
                curveToRelative(0.35f, -0.1f, 0.68f, -0.24f, 1f, -0.4f)
                verticalLineToRelative(2.85f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-8.5f)
                curveTo(2.78f, 14f, 2f, 13.22f, 2f, 12.25f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(2.1f)
                curveToRelative(-0.16f, 0.32f, -0.3f, 0.65f, -0.4f, 1f)
                horizontalLineTo(4.5f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(3f)
                arcToRelative(2.49f, 2.49f, 0f, false, true, 3.37f, 0.34f)
                curveToRelative(0.12f, -0.17f, 0.28f, -0.33f, 0.45f, -0.45f)
                curveToRelative(0.17f, 0.28f, 0.37f, 0.55f, 0.6f, 0.8f)
                arcTo(1f, 1f, 0f, false, false, 7f, 9f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineTo(9.4f)
                curveToRelative(0.32f, 0.16f, 0.65f, 0.3f, 1f, 0.4f)
                verticalLineTo(13f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(9.79f)
                close()
                moveTo(3.75f, 13f)
                horizontalLineTo(6f)
                verticalLineTo(9.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                verticalLineToRelative(2.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                close()
            }
        }.build()
        return _SeatAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _SeatAdd16: ImageVector? = null
