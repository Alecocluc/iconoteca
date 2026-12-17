package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DrinkMargarita24: ImageVector
    get() {
        if (_DrinkMargarita24 != null) {
            return _DrinkMargarita24!!
        }
        _DrinkMargarita24 = ImageVector.Builder(
            name = "DrinkMargarita24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.49f, 2.63f)
                curveToRelative(0.07f, 0.4f, -0.2f, 0.8f, -0.62f, 0.86f)
                lineToRelative(-5.49f, 0.91f)
                lineToRelative(-0.12f, 0.6f)
                horizontalLineToRelative(3.99f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(4f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3f, 3.24f)
                verticalLineToRelative(0.51f)
                arcToRelative(4f, 4f, 0f, false, true, -3.25f, 3.93f)
                verticalLineToRelative(3.07f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(-3.07f)
                arcTo(4f, 4f, 0f, false, true, 8f, 13.5f)
                verticalLineTo(13f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3f, -3.25f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(6.98f)
                lineToRelative(0.28f, -1.4f)
                curveToRelative(0.07f, -0.3f, 0.3f, -0.54f, 0.62f, -0.59f)
                lineToRelative(6f, -1f)
                curveToRelative(0.4f, -0.07f, 0.8f, 0.2f, 0.86f, 0.62f)
                close()
                moveToRelative(-8.5f, 6.12f)
                lineToRelative(0.45f, -2.25f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(2.25f)
                horizontalLineToRelative(5.48f)
                close()
                moveToRelative(5.51f, 0f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(-3.54f)
                lineToRelative(-0.45f, 2.25f)
                horizontalLineToRelative(3.99f)
                close()
            }
        }.build()
        return _DrinkMargarita24!!
    }

@Suppress("ObjectPropertyName")
private var _DrinkMargarita24: ImageVector? = null
