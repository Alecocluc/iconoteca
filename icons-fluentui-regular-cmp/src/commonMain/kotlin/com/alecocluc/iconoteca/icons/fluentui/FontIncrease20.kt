package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FontIncrease20: ImageVector
    get() {
        if (_FontIncrease20 != null) {
            return _FontIncrease20!!
        }
        _FontIncrease20 = ImageVector.Builder(
            name = "FontIncrease20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.85f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(2f, -2f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(15.5f, 3.21f)
                lineToRelative(-1.65f, 1.64f)
                close()
                moveTo(10f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.46f, 0.31f)
                lineToRelative(-4.5f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, 0.38f)
                lineToRelative(1.54f, -3.76f)
                verticalLineTo(12f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-0.07f)
                lineToRelative(1.54f, 3.76f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, -0.38f)
                lineToRelative(-4.5f, -11f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10f, 4f)
                close()
                moveToRelative(0f, 1.82f)
                lineTo(12.12f, 11f)
                horizontalLineTo(7.88f)
                lineTo(10f, 5.82f)
                close()
            }
        }.build()
        return _FontIncrease20!!
    }

@Suppress("ObjectPropertyName")
private var _FontIncrease20: ImageVector? = null
