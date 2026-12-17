package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarSparkle16: ImageVector
    get() {
        if (_CalendarSparkle16 != null) {
            return _CalendarSparkle16!!
        }
        _CalendarSparkle16 = ImageVector.Builder(
            name = "CalendarSparkle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.88f, 0.28f)
                lineToRelative(0.35f, 1.07f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, 1.4f, 1.4f)
                lineToRelative(1.07f, 0.35f)
                horizontalLineToRelative(0.02f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0f, 0.8f)
                lineToRelative(-1.07f, 0.35f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -1.4f, 1.4f)
                lineToRelative(-0.35f, 1.07f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, -0.8f, 0f)
                lineToRelative(-0.35f, -1.07f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -1.4f, -1.4f)
                lineTo(7.28f, 3.9f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0f, -0.8f)
                lineToRelative(1.07f, -0.35f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, 1.38f, -1.4f)
                lineToRelative(0.35f, -1.07f)
                arcToRelative(0.42f, 0.42f, 0f, false, true, 0.8f, 0f)
                close()
                moveToRelative(4.9f, 7.93f)
                lineToRelative(-0.76f, -0.25f)
                arcToRelative(1.58f, 1.58f, 0f, false, true, -1f, -1f)
                lineToRelative(-0.25f, -0.76f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, -0.57f, 0f)
                lineToRelative(-0.25f, 0.77f)
                arcToRelative(1.58f, 1.58f, 0f, false, true, -0.98f, 1f)
                lineToRelative(-0.77f, 0.24f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, 0f, 0.57f)
                lineToRelative(0.77f, 0.25f)
                arcToRelative(1.58f, 1.58f, 0f, false, true, 1f, 1f)
                lineToRelative(0.24f, 0.77f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, 0.58f, 0f)
                lineToRelative(0.24f, -0.77f)
                arcToRelative(1.58f, 1.58f, 0f, false, true, 1f, -1f)
                lineToRelative(0.77f, -0.24f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, 0f, -0.57f)
                horizontalLineToRelative(-0.02f)
                close()
                moveToRelative(-2.83f, 3.67f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.01f, 0.05f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11.5f, 14f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(2.93f)
                lineToRelative(-0.48f, 0.15f)
                arcTo(1.43f, 1.43f, 0f, false, false, 6.1f, 3f)
                horizontalLineTo(4.5f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(4.43f)
                lineToRelative(0.6f, 0.2f)
                curveToRelative(0.15f, 0.05f, 0.3f, 0.13f, 0.47f, 0.29f)
                curveToRelative(0.11f, 0.11f, 0.2f, 0.24f, 0.3f, 0.47f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.7f, 0f, 1.28f, -0.48f, 1.45f, -1.12f)
                close()
            }
        }.build()
        return _CalendarSparkle16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarSparkle16: ImageVector? = null
