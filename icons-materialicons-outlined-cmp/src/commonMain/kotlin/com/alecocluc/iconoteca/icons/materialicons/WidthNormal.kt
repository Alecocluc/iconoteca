package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.WidthNormal: ImageVector
    get() {
        if (_WidthNormal != null) {
            return _WidthNormal!!
        }
        _WidthNormal = ImageVector.Builder(
            name = "WidthNormal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(4f, 18f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                horizontalLineTo(4f)
                close()
                moveToRelative(6f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(10f, 0f)
                horizontalLineToRelative(-4f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                close()
            }
        }.build()
        return _WidthNormal!!
    }

@Suppress("ObjectPropertyName")
private var _WidthNormal: ImageVector? = null
