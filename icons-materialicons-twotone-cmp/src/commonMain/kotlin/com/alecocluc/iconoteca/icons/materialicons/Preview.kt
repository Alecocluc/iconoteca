package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Preview: ImageVector
    get() {
        if (_Preview != null) {
            return _Preview!!
        }
        _Preview = ImageVector.Builder(
            name = "Preview",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(19f, 19f)
                horizontalLineTo(5f)
                verticalLineTo(7f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-7f, -8.5f)
                curveToRelative(1.84f, 0f, 3.48f, 0.96f, 4.34f, 2.5f)
                curveToRelative(-0.86f, 1.54f, -2.5f, 2.5f, -4.34f, 2.5f)
                reflectiveCurveToRelative(-3.48f, -0.96f, -4.34f, -2.5f)
                curveToRelative(0.86f, -1.54f, 2.5f, -2.5f, 4.34f, -2.5f)
                moveTo(12f, 9f)
                curveToRelative(-2.73f, 0f, -5.06f, 1.66f, -6f, 4f)
                curveToRelative(0.94f, 2.34f, 3.27f, 4f, 6f, 4f)
                reflectiveCurveToRelative(5.06f, -1.66f, 6f, -4f)
                curveToRelative(-0.94f, -2.34f, -3.27f, -4f, -6f, -4f)
                close()
                moveToRelative(0f, 5.5f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(0f, 16f)
                horizontalLineTo(5f)
                verticalLineTo(7f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-7f, -8.5f)
                curveToRelative(1.84f, 0f, 3.48f, 0.96f, 4.34f, 2.5f)
                curveToRelative(-0.86f, 1.54f, -2.5f, 2.5f, -4.34f, 2.5f)
                reflectiveCurveToRelative(-3.48f, -0.96f, -4.34f, -2.5f)
                curveToRelative(0.86f, -1.54f, 2.5f, -2.5f, 4.34f, -2.5f)
                moveTo(12f, 9f)
                curveToRelative(-2.73f, 0f, -5.06f, 1.66f, -6f, 4f)
                curveToRelative(0.94f, 2.34f, 3.27f, 4f, 6f, 4f)
                reflectiveCurveToRelative(5.06f, -1.66f, 6f, -4f)
                curveToRelative(-0.94f, -2.34f, -3.27f, -4f, -6f, -4f)
                close()
                moveToRelative(0f, 5.5f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                close()
            }
        }.build()
        return _Preview!!
    }

@Suppress("ObjectPropertyName")
private var _Preview: ImageVector? = null
