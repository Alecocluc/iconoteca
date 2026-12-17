package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClockSparkle20: ImageVector
    get() {
        if (_ClockSparkle20 != null) {
            return _ClockSparkle20!!
        }
        _ClockSparkle20 = ImageVector.Builder(
            name = "ClockSparkle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, true, -1.31f, 15.9f)
                lineToRelative(0.44f, -0.15f)
                arcTo(1.33f, 1.33f, 0f, false, false, 9.9f, 17f)
                horizontalLineTo(10f)
                arcToRelative(7f, 7f, 0f, true, false, -6.33f, -9.99f)
                arcToRelative(1.42f, 1.42f, 0f, false, false, -1.27f, 0.5f)
                arcTo(8f, 8f, 0f, false, true, 10f, 2f)
                close()
                moveToRelative(-0.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineTo(10f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.41f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(3.88f, 8.28f)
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
                lineTo(0.28f, 11.9f)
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
            }
        }.build()
        return _ClockSparkle20!!
    }

@Suppress("ObjectPropertyName")
private var _ClockSparkle20: ImageVector? = null
