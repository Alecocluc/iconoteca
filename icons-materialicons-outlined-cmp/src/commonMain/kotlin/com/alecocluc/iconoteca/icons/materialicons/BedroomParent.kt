package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.BedroomParent: ImageVector
    get() {
        if (_BedroomParent != null) {
            return _BedroomParent!!
        }
        _BedroomParent = ImageVector.Builder(
            name = "BedroomParent",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.35f, 11.45f)
                verticalLineTo(9f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(13f)
                curveToRelative(-0.37f, 0f, -0.72f, 0.12f, -1f, 0.32f)
                curveToRelative(-0.28f, -0.2f, -0.63f, -0.32f, -1f, -0.32f)
                horizontalLineTo(7.65f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(2.45f)
                curveToRelative(-0.4f, 0.46f, -0.65f, 1.06f, -0.65f, 1.72f)
                verticalLineTo(17f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(11f)
                verticalLineTo(17f)
                horizontalLineTo(19f)
                verticalLineToRelative(-3.83f)
                curveToRelative(0f, -0.66f, -0.25f, -1.26f, -0.65f, -1.72f)
                close()
                moveToRelative(-1.6f, -0.95f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-9.5f, -2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-2f)
                close()
                moveTo(17.5f, 14f)
                horizontalLineToRelative(-11f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(9f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1f)
                close()
                moveTo(20f, 4f)
                verticalLineToRelative(16f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                horizontalLineToRelative(16f)
                moveToRelative(0f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
            }
        }.build()
        return _BedroomParent!!
    }

@Suppress("ObjectPropertyName")
private var _BedroomParent: ImageVector? = null
