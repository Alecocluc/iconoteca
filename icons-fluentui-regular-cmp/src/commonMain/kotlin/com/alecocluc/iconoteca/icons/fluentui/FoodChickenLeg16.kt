package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FoodChickenLeg16: ImageVector
    get() {
        if (_FoodChickenLeg16 != null) {
            return _FoodChickenLeg16!!
        }
        _FoodChickenLeg16 = ImageVector.Builder(
            name = "FoodChickenLeg16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 5f)
                arcToRelative(4f, 4f, 0f, false, false, -7.94f, -0.68f)
                curveToRelative(-0.2f, 0.62f, -0.38f, 1.1f, -0.54f, 1.45f)
                lineTo(4.15f, 8.15f)
                arcTo(0.5f, 0.5f, 0f, false, false, 4.5f, 9f)
                horizontalLineToRelative(0.08f)
                lineToRelative(-1.49f, 1.48f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.08f, 0.02f)
                arcToRelative(2f, 2f, 0f, false, false, -1.22f, 3.59f)
                curveToRelative(0.05f, 0.03f, 0.1f, 0.08f, 0.13f, 0.13f)
                arcTo(2f, 2f, 0f, false, false, 5.5f, 13f)
                lineToRelative(0.01f, -0.08f)
                verticalLineToRelative(-0.01f)
                lineTo(7f, 11.43f)
                verticalLineToRelative(0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, 0.35f)
                lineToRelative(2.36f, -2.35f)
                curveToRelative(0.37f, -0.17f, 0.88f, -0.37f, 1.56f, -0.57f)
                arcTo(4f, 4f, 0f, false, false, 15f, 5f)
                close()
                moveToRelative(-8f, 5.01f)
                lineToRelative(-2.2f, 2.2f)
                curveToRelative(-0.23f, 0.23f, -0.3f, 0.54f, -0.3f, 0.79f)
                arcToRelative(1f, 1f, 0f, false, true, -1.8f, 0.6f)
                curveToRelative(-0.08f, -0.1f, -0.2f, -0.22f, -0.3f, -0.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.6f, -1.8f)
                curveToRelative(0.25f, 0f, 0.56f, -0.07f, 0.8f, -0.3f)
                lineTo(5.99f, 9f)
                horizontalLineTo(7f)
                verticalLineToRelative(1.01f)
                close()
                moveTo(11f, 2f)
                arcToRelative(3f, 3f, 0f, false, true, 0.5f, 5.96f)
                curveToRelative(-0.78f, 0.24f, -1.36f, 0.47f, -1.79f, 0.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.14f, 0.1f)
                lineTo(8f, 10.29f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(5.7f)
                lineToRelative(1.6f, -1.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, -0.14f)
                arcToRelative(14.19f, 14.19f, 0f, false, false, 0.64f, -1.75f)
                arcTo(3f, 3f, 0f, false, true, 11f, 2f)
                close()
            }
        }.build()
        return _FoodChickenLeg16!!
    }

@Suppress("ObjectPropertyName")
private var _FoodChickenLeg16: ImageVector? = null
