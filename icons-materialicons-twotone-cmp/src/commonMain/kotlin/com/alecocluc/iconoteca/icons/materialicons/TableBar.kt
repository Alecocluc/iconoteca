package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.TableBar: ImageVector
    get() {
        if (_TableBar != null) {
            return _TableBar!!
        }
        _TableBar = ImageVector.Builder(
            name = "TableBar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(4.28f, 7.5f)
                arcToRelative(7.72f, 1.5f, 0f, true, false, 15.44f, 0f)
                arcToRelative(7.72f, 1.5f, 0f, true, false, -15.44f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 7.5f)
                curveTo(22f, 5.57f, 17.52f, 4f, 12f, 4f)
                reflectiveCurveTo(2f, 5.57f, 2f, 7.5f)
                curveToRelative(0f, 1.81f, 3.95f, 3.31f, 9f, 3.48f)
                verticalLineTo(15f)
                horizontalLineTo(9.35f)
                curveToRelative(-0.82f, 0f, -1.55f, 0.5f, -1.86f, 1.26f)
                lineTo(6f, 20f)
                horizontalLineToRelative(2f)
                lineToRelative(1.2f, -3f)
                horizontalLineToRelative(5.6f)
                lineToRelative(1.2f, 3f)
                horizontalLineToRelative(2f)
                lineToRelative(-1.5f, -3.74f)
                curveToRelative(-0.3f, -0.76f, -1.04f, -1.26f, -1.85f, -1.26f)
                horizontalLineTo(13f)
                verticalLineToRelative(-4.02f)
                curveToRelative(5.05f, -0.17f, 9f, -1.67f, 9f, -3.48f)
                close()
                moveTo(12f, 9f)
                curveToRelative(-4.05f, 0f, -6.74f, -0.86f, -7.72f, -1.5f)
                curveTo(5.26f, 6.86f, 7.95f, 6f, 12f, 6f)
                reflectiveCurveToRelative(6.74f, 0.86f, 7.72f, 1.5f)
                curveTo(18.74f, 8.14f, 16.05f, 9f, 12f, 9f)
                close()
            }
        }.build()
        return _TableBar!!
    }

@Suppress("ObjectPropertyName")
private var _TableBar: ImageVector? = null
