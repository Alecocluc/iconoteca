package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.EditAttributes: ImageVector
    get() {
        if (_EditAttributes != null) {
            return _EditAttributes!!
        }
        _EditAttributes = ImageVector.Builder(
            name = "EditAttributes",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(17.63f, 9f)
                horizontalLineTo(6.37f)
                curveTo(5.09f, 9f, 4f, 10.37f, 4f, 12f)
                reflectiveCurveToRelative(1.09f, 3f, 2.37f, 3f)
                horizontalLineToRelative(11.26f)
                curveToRelative(1.28f, 0f, 2.37f, -1.37f, 2.37f, -3f)
                reflectiveCurveToRelative(-1.09f, -3f, -2.37f, -3f)
                close()
                moveTo(7.24f, 14.46f)
                lineToRelative(-2.57f, -2.57f)
                lineToRelative(0.7f, -0.7f)
                lineToRelative(1.87f, 1.87f)
                lineToRelative(3.52f, -3.52f)
                lineToRelative(0.7f, 0.7f)
                lineToRelative(-4.22f, 4.22f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.63f, 7f)
                horizontalLineTo(6.37f)
                curveTo(3.96f, 7f, 2f, 9.24f, 2f, 12f)
                reflectiveCurveToRelative(1.96f, 5f, 4.37f, 5f)
                horizontalLineToRelative(11.26f)
                curveToRelative(2.41f, 0f, 4.37f, -2.24f, 4.37f, -5f)
                reflectiveCurveToRelative(-1.96f, -5f, -4.37f, -5f)
                close()
                moveToRelative(0f, 8f)
                horizontalLineTo(6.37f)
                curveTo(5.09f, 15f, 4f, 13.63f, 4f, 12f)
                reflectiveCurveToRelative(1.09f, -3f, 2.37f, -3f)
                horizontalLineToRelative(11.26f)
                curveTo(18.91f, 9f, 20f, 10.37f, 20f, 12f)
                reflectiveCurveToRelative(-1.09f, 3f, -2.37f, 3f)
                close()
                moveTo(7.24f, 13.06f)
                lineToRelative(-1.87f, -1.87f)
                lineToRelative(-0.7f, 0.7f)
                lineToRelative(2.57f, 2.57f)
                lineToRelative(4.22f, -4.22f)
                lineToRelative(-0.7f, -0.7f)
                close()
            }
        }.build()
        return _EditAttributes!!
    }

@Suppress("ObjectPropertyName")
private var _EditAttributes: ImageVector? = null
