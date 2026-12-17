package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FilterDrama: ImageVector
    get() {
        if (_FilterDrama != null) {
            return _FilterDrama!!
        }
        _FilterDrama = ImageVector.Builder(
            name = "FilterDrama",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(19f, 12f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-0.5f)
                curveTo(17.5f, 8.47f, 15.03f, 6f, 12f, 6f)
                curveToRelative(-1.8f, 0f, -3.39f, 0.88f, -4.4f, 2.22f)
                curveToRelative(2.54f, 0.7f, 4.4f, 3.02f, 4.4f, 5.78f)
                horizontalLineToRelative(-2f)
                curveToRelative(0f, -2.21f, -1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                horizontalLineToRelative(13f)
                curveToRelative(1.65f, 0f, 3f, -1.35f, 3f, -3f)
                reflectiveCurveToRelative(-1.35f, -3f, -3f, -3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.35f, 10.04f)
                arcTo(7.49f, 7.49f, 0f, false, false, 12f, 4f)
                arcToRelative(7.48f, 7.48f, 0f, false, false, -6.64f, 4.04f)
                arcTo(5.996f, 5.996f, 0f, false, false, 0f, 14f)
                curveToRelative(0f, 3.31f, 2.69f, 6f, 6f, 6f)
                horizontalLineToRelative(13f)
                curveToRelative(2.76f, 0f, 5f, -2.24f, 5f, -5f)
                curveToRelative(0f, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f)
                close()
                moveTo(19f, 18f)
                horizontalLineTo(6f)
                curveToRelative(-2.21f, 0f, -4f, -1.79f, -4f, -4f)
                reflectiveCurveToRelative(1.79f, -4f, 4f, -4f)
                reflectiveCurveToRelative(4f, 1.79f, 4f, 4f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -2.76f, -1.86f, -5.08f, -4.4f, -5.78f)
                curveTo(8.61f, 6.88f, 10.2f, 6f, 12f, 6f)
                curveToRelative(3.03f, 0f, 5.5f, 2.47f, 5.5f, 5.5f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(19f)
                curveToRelative(1.65f, 0f, 3f, 1.35f, 3f, 3f)
                reflectiveCurveToRelative(-1.35f, 3f, -3f, 3f)
                close()
            }
        }.build()
        return _FilterDrama!!
    }

@Suppress("ObjectPropertyName")
private var _FilterDrama: ImageVector? = null
