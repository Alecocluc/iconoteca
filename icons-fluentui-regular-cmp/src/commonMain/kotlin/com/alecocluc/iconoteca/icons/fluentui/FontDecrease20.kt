package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FontDecrease20: ImageVector
    get() {
        if (_FontDecrease20 != null) {
            return _FontDecrease20!!
        }
        _FontDecrease20 = ImageVector.Builder(
            name = "FontDecrease20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.65f, 1.64f)
                lineToRelative(1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(10f, 4f)
                curveToRelative(0.2f, 0f, 0.39f, 0.12f, 0.46f, 0.31f)
                lineToRelative(4.5f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.92f, 0.38f)
                lineToRelative(-1.54f, -3.76f)
                verticalLineTo(12f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-0.07f)
                lineTo(5.96f, 15.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.92f, -0.38f)
                lineToRelative(4.5f, -11f)
                arcTo(0.5f, 0.5f, 0f, false, true, 10f, 4f)
                close()
                moveToRelative(-2.12f, 7f)
                horizontalLineToRelative(4.24f)
                lineTo(10f, 5.82f)
                lineTo(7.88f, 11f)
                close()
            }
        }.build()
        return _FontDecrease20!!
    }

@Suppress("ObjectPropertyName")
private var _FontDecrease20: ImageVector? = null
