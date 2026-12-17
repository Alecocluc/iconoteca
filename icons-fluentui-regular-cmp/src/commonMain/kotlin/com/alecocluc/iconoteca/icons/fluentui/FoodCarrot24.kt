package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FoodCarrot24: ImageVector
    get() {
        if (_FoodCarrot24 != null) {
            return _FoodCarrot24!!
        }
        _FoodCarrot24 = ImageVector.Builder(
            name = "FoodCarrot24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(4.01f)
                arcToRelative(4.56f, 4.56f, 0f, false, false, -6.3f, 1.22f)
                lineToRelative(-7.34f, 10.8f)
                curveToRelative(-0.56f, 0.82f, -0.45f, 1.92f, 0.25f, 2.61f)
                curveToRelative(0.71f, 0.71f, 1.84f, 0.8f, 2.67f, 0.23f)
                lineToRelative(10.79f, -7.46f)
                arcTo(4.45f, 4.45f, 0f, false, false, 17.24f, 8f)
                horizontalLineToRelative(4.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-2.69f)
                lineToRelative(3.22f, -3.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(17.5f, 5.44f)
                verticalLineTo(2.75f)
                close()
                moveToRelative(-6.54f, 6.06f)
                arcToRelative(3.04f, 3.04f, 0f, false, true, 4.65f, -0.44f)
                arcToRelative(2.97f, 2.97f, 0f, false, true, -0.4f, 4.56f)
                lineTo(4.4f, 20.4f)
                arcToRelative(0.58f, 0.58f, 0f, false, true, -0.73f, -0.06f)
                arcToRelative(0.56f, 0.56f, 0f, false, true, -0.07f, -0.72f)
                lineToRelative(7.35f, -10.8f)
                close()
            }
        }.build()
        return _FoodCarrot24!!
    }

@Suppress("ObjectPropertyName")
private var _FoodCarrot24: ImageVector? = null
