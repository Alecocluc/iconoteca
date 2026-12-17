package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PersonRemoveAlt1: ImageVector
    get() {
        if (_PersonRemoveAlt1 != null) {
            return _PersonRemoveAlt1!!
        }
        _PersonRemoveAlt1 = ImageVector.Builder(
            name = "PersonRemoveAlt1",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(10f, 16f)
                curveToRelative(2.69f, 0f, 5.77f, 1.28f, 6f, 2f)
                horizontalLineTo(4f)
                curveToRelative(0.2f, -0.71f, 3.3f, -2f, 6f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8f, 8f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 8f)
                curveToRelative(0f, -2.21f, -1.79f, -4f, -4f, -4f)
                reflectiveCurveTo(6f, 5.79f, 6f, 8f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                close()
                moveToRelative(-2f, 0f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                close()
                moveTo(2f, 18f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -2.66f, -5.33f, -4f, -8f, -4f)
                reflectiveCurveToRelative(-8f, 1.34f, -8f, 4f)
                close()
                moveToRelative(2f, 0f)
                curveToRelative(0.2f, -0.71f, 3.3f, -2f, 6f, -2f)
                curveToRelative(2.69f, 0f, 5.77f, 1.28f, 6f, 2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(13f, -8f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _PersonRemoveAlt1!!
    }

@Suppress("ObjectPropertyName")
private var _PersonRemoveAlt1: ImageVector? = null
