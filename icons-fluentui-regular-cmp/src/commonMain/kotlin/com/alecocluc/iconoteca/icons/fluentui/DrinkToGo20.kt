package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DrinkToGo20: ImageVector
    get() {
        if (_DrinkToGo20 != null) {
            return _DrinkToGo20!!
        }
        _DrinkToGo20 = ImageVector.Builder(
            name = "DrinkToGo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.85f, 2.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(12.71f, 4f)
                horizontalLineToRelative(1.62f)
                curveToRelative(0.31f, 0f, 0.6f, 0.2f, 0.7f, 0.5f)
                lineToRelative(0.92f, 2.5f)
                curveToRelative(0.18f, 0.48f, -0.18f, 1f, -0.7f, 1f)
                horizontalLineToRelative(-0.34f)
                lineToRelative(-1.43f, 8.34f)
                arcTo(2f, 2f, 0f, false, true, 11.51f, 18f)
                horizontalLineTo(8.5f)
                arcToRelative(2f, 2f, 0f, false, true, -1.97f, -1.66f)
                lineTo(5.09f, 8f)
                horizontalLineToRelative(-0.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, -1.01f)
                lineToRelative(0.92f, -2.5f)
                curveToRelative(0.1f, -0.3f, 0.39f, -0.49f, 0.7f, -0.49f)
                horizontalLineToRelative(5.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.08f, -0.1f)
                lineToRelative(1.75f, -1.75f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(6.1f, 8f)
                lineToRelative(1.4f, 8.17f)
                arcToRelative(1f, 1f, 0f, false, false, 0.99f, 0.83f)
                horizontalLineToRelative(3.02f)
                arcToRelative(1f, 1f, 0f, false, false, 0.99f, -0.83f)
                lineTo(13.9f, 8f)
                horizontalLineTo(6.1f)
                close()
                moveToRelative(-1f, -1f)
                horizontalLineToRelative(9.79f)
                lineToRelative(-0.73f, -2f)
                horizontalLineTo(5.85f)
                lineTo(5.1f, 7f)
                close()
            }
        }.build()
        return _DrinkToGo20!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkToGo20: ImageVector? = null
