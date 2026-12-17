package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DrinkToGo24: ImageVector
    get() {
        if (_DrinkToGo24 != null) {
            return _DrinkToGo24!!
        }
        _DrinkToGo24 = ImageVector.Builder(
            name = "DrinkToGo24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.72f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineTo(15.56f, 4.5f)
                horizontalLineToRelative(2.2f)
                curveToRelative(0.3f, 0f, 0.59f, 0.2f, 0.7f, 0.5f)
                lineToRelative(1.25f, 3.5f)
                curveToRelative(0.17f, 0.49f, -0.2f, 1f, -0.7f, 1f)
                horizontalLineToRelative(-1.05f)
                lineToRelative(-1.6f, 10.05f)
                arcTo(2.89f, 2.89f, 0f, false, true, 13.4f, 22f)
                horizontalLineToRelative(-2.8f)
                curveToRelative(-1.5f, 0f, -2.76f, -0.99f, -2.97f, -2.44f)
                lineTo(6.05f, 9.5f)
                horizontalLineTo(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, -1f)
                lineTo(5.53f, 5f)
                curveToRelative(0.11f, -0.3f, 0.4f, -0.5f, 0.71f, -0.5f)
                horizontalLineToRelative(7.19f)
                lineToRelative(2.28f, -2.28f)
                close()
                moveToRelative(0.72f, 7.28f)
                horizontalLineTo(7.56f)
                lineToRelative(1.56f, 9.84f)
                curveToRelative(0.1f, 0.7f, 0.69f, 1.16f, 1.48f, 1.16f)
                horizontalLineToRelative(2.8f)
                curveToRelative(0.8f, 0f, 1.38f, -0.47f, 1.49f, -1.17f)
                lineToRelative(1.55f, -9.83f)
                close()
                moveToRelative(0.78f, -3.5f)
                horizontalLineTo(6.78f)
                lineToRelative(-0.72f, 2f)
                horizontalLineToRelative(11.88f)
                lineToRelative(-0.72f, -2f)
                close()
            }
        }.build()
        return _DrinkToGo24!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkToGo24: ImageVector? = null
