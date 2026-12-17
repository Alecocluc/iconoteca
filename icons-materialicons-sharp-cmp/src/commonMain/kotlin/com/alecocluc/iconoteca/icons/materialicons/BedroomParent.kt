package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.BedroomParent: ImageVector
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
                moveTo(6.5f, 12f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-11f)
                close()
                moveToRelative(0.75f, -3.5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(5.5f, 0f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 2f)
                horizontalLineTo(2f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(20f)
                verticalLineTo(2f)
                close()
                moveToRelative(-3f, 15f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-11f)
                verticalLineTo(17f)
                horizontalLineTo(5f)
                verticalLineToRelative(-5f)
                lineToRelative(0.65f, -0.55f)
                verticalLineTo(7f)
                horizontalLineTo(11f)
                curveToRelative(0.37f, 0f, 0.72f, 0.12f, 1f, 0.32f)
                curveToRelative(0.28f, -0.2f, 0.63f, -0.32f, 1f, -0.32f)
                horizontalLineToRelative(5.35f)
                verticalLineToRelative(4.45f)
                lineTo(19f, 12f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _BedroomParent!!
    }

@Suppress("ObjectPropertyName")
private var _BedroomParent: ImageVector? = null
