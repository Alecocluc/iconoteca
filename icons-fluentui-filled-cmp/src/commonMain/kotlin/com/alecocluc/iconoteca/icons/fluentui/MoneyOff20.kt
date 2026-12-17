package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MoneyOff20: ImageVector
    get() {
        if (_MoneyOff20 != null) {
            return _MoneyOff20!!
        }
        _MoneyOff20 = ImageVector.Builder(
            name = "MoneyOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(3.3f, 4.01f)
                curveTo(2.57f, 4.11f, 2f, 4.74f, 2f, 5.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9.8f)
                lineToRelative(1f, 1f)
                horizontalLineTo(4.08f)
                curveToRelative(0.2f, 0.58f, 0.76f, 1f, 1.41f, 1f)
                horizontalLineToRelative(9f)
                curveToRelative(0.25f, 0f, 0.49f, -0.03f, 0.72f, -0.07f)
                lineToRelative(1.93f, 1.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(6.98f, 8.39f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.37f, -2.37f)
                lineToRelative(2.37f, 2.37f)
                close()
                moveTo(5.9f, 6.61f)
                arcTo(2f, 2f, 0f, false, true, 4f, 8f)
                horizontalLineTo(3f)
                verticalLineTo(7f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-0.3f)
                lineToRelative(0.9f, 0.91f)
                close()
                moveTo(3f, 11f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineTo(5f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                close()
                moveToRelative(6.42f, -3.7f)
                lineToRelative(1.28f, 1.28f)
                lineToRelative(1.95f, 1.95f)
                arcTo(2f, 2f, 0f, false, true, 14f, 10f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, false, -0.65f, 0.24f)
                lineToRelative(2.27f, 2.26f)
                curveToRelative(0.24f, -0.27f, 0.38f, -0.62f, 0.38f, -1f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(6.12f)
                lineToRelative(3.3f, 3.3f)
                close()
                moveTo(15f, 7f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(1.33f, 7.2f)
                lineToRelative(0.7f, 0.72f)
                curveToRelative(0.6f, -0.63f, 0.97f, -1.48f, 0.97f, -2.42f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.65f, -0.42f, -1.2f, -1f, -1.41f)
                verticalLineToRelative(6.41f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.67f, 1.7f)
                close()
            }
        }.build()
        return _MoneyOff20!!
    }

@Suppress("ObjectPropertyName")
private var _MoneyOff20: ImageVector? = null
