package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Tour: ImageVector
    get() {
        if (_Tour != null) {
            return _Tour!!
        }
        _Tour = ImageVector.Builder(
            name = "Tour",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 12f)
                verticalLineTo(6f)
                horizontalLineToRelative(11.05f)
                lineToRelative(-1.2f, 3f)
                lineToRelative(1.2f, 3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 4f)
                horizontalLineTo(7f)
                verticalLineTo(2f)
                horizontalLineTo(5f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(14f)
                lineToRelative(-2f, -5f)
                lineToRelative(2f, -5f)
                close()
                moveTo(7f, 12f)
                verticalLineTo(6f)
                horizontalLineToRelative(11.05f)
                lineToRelative(-1.2f, 3f)
                lineToRelative(1.2f, 3f)
                horizontalLineTo(7f)
                close()
                moveToRelative(7f, -3f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                close()
            }
        }.build()
        return _Tour!!
    }

@Suppress("ObjectPropertyName")
private var _Tour: ImageVector? = null
