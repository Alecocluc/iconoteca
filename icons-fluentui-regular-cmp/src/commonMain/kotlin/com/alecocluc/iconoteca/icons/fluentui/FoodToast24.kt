package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FoodToast24: ImageVector
    get() {
        if (_FoodToast24 != null) {
            return _FoodToast24!!
        }
        _FoodToast24 = ImageVector.Builder(
            name = "FoodToast24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(9f, 13.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineTo(9f)
                close()
                moveTo(2f, 7.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(10.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, 3.5f, 7.96f)
                verticalLineToRelative(7.79f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-13f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-7.79f)
                arcTo(4.74f, 4.74f, 0f, false, true, 2f, 7.75f)
                close()
                moveTo(6.75f, 4.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -2.23f, 5.61f)
                curveToRelative(0.15f, 0.14f, 0.23f, 0.34f, 0.23f, 0.54f)
                verticalLineToRelative(8.1f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(10f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-7.7f)
                curveToRelative(0f, -0.24f, 0.12f, -0.47f, 0.33f, -0.61f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -1.83f, -5.94f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(19.5f, 7.75f)
                curveToRelative(0f, 1.49f, -0.68f, 2.81f, -1.75f, 3.68f)
                verticalLineToRelative(7.32f)
                curveToRelative(0f, 0.26f, -0.05f, 0.52f, -0.13f, 0.75f)
                horizontalLineToRelative(0.88f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-8.1f)
                curveToRelative(0f, -0.2f, 0.08f, -0.4f, 0.23f, -0.54f)
                arcToRelative(3.24f, 3.24f, 0f, false, false, -1.08f, -5.4f)
                curveToRelative(0.69f, 0.82f, 1.1f, 1.88f, 1.1f, 3.04f)
                close()
            }
        }.build()
        return _FoodToast24!!
    }

@Suppress("ObjectPropertyName")
private var _FoodToast24: ImageVector? = null
