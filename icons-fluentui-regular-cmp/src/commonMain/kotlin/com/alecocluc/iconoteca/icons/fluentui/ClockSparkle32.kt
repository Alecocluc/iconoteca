package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClockSparkle32: ImageVector
    get() {
        if (_ClockSparkle32 != null) {
            return _ClockSparkle32!!
        }
        _ClockSparkle32 = ImageVector.Builder(
            name = "ClockSparkle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(15f, 8f)
                arcToRelative(14f, 14f, 0f, false, true, -17.02f, 13.67f)
                lineToRelative(0.13f, -0.43f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, 0.24f, -0.23f)
                lineToRelative(0.91f, -0.3f)
                arcToRelative(2f, 2f, 0f, false, false, 0.97f, -0.73f)
                lineTo(16f, 28f)
                arcTo(12f, 12f, 0f, true, false, 4.44f, 12.78f)
                lineToRelative(-0.22f, 0.14f)
                curveToRelative(-0.36f, 0.24f, -0.64f, 0.6f, -0.8f, 1f)
                lineToRelative(-0.55f, 1.72f)
                arcToRelative(2.08f, 2.08f, 0f, false, true, -0.85f, 1.07f)
                lineTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 28f, 0f)
                close()
                moveTo(3.49f, 21.51f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, 0.84f, 1.36f)
                lineToRelative(0.54f, 1.69f)
                arcToRelative(0.66f, 0.66f, 0f, false, false, 1.26f, 0f)
                lineToRelative(0.54f, -1.69f)
                arcToRelative(3.47f, 3.47f, 0f, false, true, 2.2f, -2.2f)
                lineToRelative(1.69f, -0.54f)
                arcToRelative(0.66f, 0.66f, 0f, false, false, 0f, -1.25f)
                lineToRelative(-0.04f, -0.01f)
                lineToRelative(-1.68f, -0.55f)
                arcToRelative(3.47f, 3.47f, 0f, false, true, -2.2f, -2.2f)
                lineToRelative(-0.55f, -1.68f)
                arcToRelative(0.66f, 0.66f, 0f, false, false, -1.25f, 0f)
                lineToRelative(-0.55f, 1.69f)
                lineToRelative(-0.01f, 0.04f)
                arcToRelative(3.47f, 3.47f, 0f, false, true, -2.15f, 2.15f)
                lineToRelative(-1.69f, 0.55f)
                arcToRelative(0.66f, 0.66f, 0f, false, false, 0f, 1.25f)
                lineToRelative(1.69f, 0.55f)
                curveToRelative(0.51f, 0.17f, 0.98f, 0.46f, 1.36f, 0.84f)
                close()
                moveToRelative(9.33f, 4.85f)
                lineToRelative(0.92f, 0.3f)
                horizontalLineToRelative(0.02f)
                arcToRelative(0.36f, 0.36f, 0f, false, true, 0f, 0.68f)
                lineToRelative(-0.92f, 0.3f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, -1.2f, 1.2f)
                lineToRelative(-0.3f, 0.92f)
                arcToRelative(0.36f, 0.36f, 0f, false, true, -0.68f, 0f)
                lineToRelative(-0.3f, -0.92f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, -1.2f, -1.2f)
                lineToRelative(-0.92f, -0.3f)
                arcToRelative(0.36f, 0.36f, 0f, false, true, 0f, -0.68f)
                lineToRelative(0.92f, -0.3f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, 1.18f, -1.2f)
                lineToRelative(0.3f, -0.92f)
                arcToRelative(0.36f, 0.36f, 0f, false, true, 0.68f, 0f)
                lineToRelative(0.3f, 0.92f)
                arcToRelative(1.89f, 1.89f, 0f, false, false, 1.2f, 1.2f)
                close()
            }
        }.build()
        return _ClockSparkle32!!
    }

@Suppress("ObjectPropertyName")
private var _ClockSparkle32: ImageVector? = null
