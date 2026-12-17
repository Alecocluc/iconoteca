package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BedroomChild: ImageVector
    get() {
        if (_BedroomChild != null) {
            return _BedroomChild!!
        }
        _BedroomChild = ImageVector.Builder(
            name = "BedroomChild",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 8.5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                close()
                moveToRelative(6.64f, 3.5f)
                horizontalLineTo(8.37f)
                arcToRelative(0.87f, 0.87f, 0f, false, false, -0.87f, 0.87f)
                horizontalLineToRelative(0.01f)
                verticalLineTo(14f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-1.13f)
                arcToRelative(0.87f, 0.87f, 0f, false, false, -0.87f, -0.87f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-2.75f, 15f)
                curveToRelative(-0.41f, 0f, -0.75f, -0.34f, -0.75f, -0.75f)
                verticalLineToRelative(-0.75f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                reflectiveCurveTo(6f, 16.66f, 6f, 16.25f)
                verticalLineToRelative(-3.38f)
                curveToRelative(0f, -1f, 0.62f, -1.85f, 1.5f, -2.2f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(1.67f)
                curveToRelative(0.88f, 0.35f, 1.5f, 1.2f, 1.5f, 2.2f)
                verticalLineToRelative(3.38f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _BedroomChild!!
    }

@Suppress("ObjectPropertyName")
private var _BedroomChild: ImageVector? = null
