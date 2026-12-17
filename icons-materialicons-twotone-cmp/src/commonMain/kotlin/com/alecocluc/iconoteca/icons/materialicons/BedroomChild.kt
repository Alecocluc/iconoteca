package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.BedroomChild: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(4f, 20f)
                horizontalLineToRelative(16f)
                verticalLineTo(4f)
                horizontalLineTo(4f)
                verticalLineToRelative(16f)
                close()
                moveToRelative(2f, -7.13f)
                curveToRelative(0f, -1f, 0.62f, -1.85f, 1.5f, -2.2f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(1.67f)
                curveToRelative(0.88f, 0.35f, 1.5f, 1.2f, 1.5f, 2.2f)
                verticalLineTo(17f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-9f)
                verticalLineTo(17f)
                horizontalLineTo(6f)
                verticalLineToRelative(-4.13f)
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
                moveToRelative(0f, 18f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(16f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 15.5f)
                horizontalLineToRelative(9f)
                verticalLineTo(17f)
                horizontalLineTo(18f)
                verticalLineToRelative(-4.13f)
                curveToRelative(0f, -1f, -0.62f, -1.85f, -1.5f, -2.2f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(1.67f)
                curveToRelative(-0.88f, 0.35f, -1.5f, 1.2f, -1.5f, 2.2f)
                verticalLineTo(17f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1.5f)
                close()
                moveToRelative(1.5f, -7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                verticalLineToRelative(-2f)
                close()
                moveTo(8.37f, 12f)
                horizontalLineToRelative(7.27f)
                curveToRelative(0.48f, 0f, 0.87f, 0.39f, 0.87f, 0.87f)
                verticalLineTo(14f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-1.13f)
                horizontalLineTo(7.5f)
                curveToRelative(0f, -0.48f, 0.39f, -0.87f, 0.87f, -0.87f)
                close()
            }
        }.build()
        return _BedroomChild!!
    }

@Suppress("ObjectPropertyName")
private var _BedroomChild: ImageVector? = null
