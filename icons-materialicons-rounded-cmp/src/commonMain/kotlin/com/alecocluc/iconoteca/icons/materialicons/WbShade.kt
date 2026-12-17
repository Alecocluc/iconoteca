package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WbShade: ImageVector
    get() {
        if (_WbShade != null) {
            return _WbShade!!
        }
        _WbShade = ImageVector.Builder(
            name = "WbShade",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 14.13f)
                curveToRelative(0f, 0.23f, 0.09f, 0.46f, 0.26f, 0.63f)
                lineToRelative(4.98f, 4.98f)
                curveToRelative(0.17f, 0.17f, 0.39f, 0.26f, 0.62f, 0.26f)
                curveToRelative(0.79f, 0f, 1.18f, -0.95f, 0.62f, -1.51f)
                lineToRelative(-4.98f, -4.98f)
                curveToRelative(-0.55f, -0.56f, -1.5f, -0.16f, -1.5f, 0.62f)
                close()
                moveTo(15f, 20f)
                horizontalLineToRelative(2f)
                lineToRelative(-3f, -3f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
                moveTo(7.65f, 4.35f)
                lineToRelative(-4.8f, 4.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, 0.85f)
                horizontalLineTo(4f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(0.79f)
                curveToRelative(0.45f, 0f, 0.67f, -0.54f, 0.35f, -0.85f)
                lineToRelative(-4.79f, -4.8f)
                arcToRelative(0.501f, 0.501f, 0f, false, false, -0.7f, 0f)
                close()
                moveTo(9f, 14f)
                horizontalLineTo(7f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                close()
            }
        }.build()
        return _WbShade!!
    }

@Suppress("ObjectPropertyName")
private var _WbShade: ImageVector? = null
