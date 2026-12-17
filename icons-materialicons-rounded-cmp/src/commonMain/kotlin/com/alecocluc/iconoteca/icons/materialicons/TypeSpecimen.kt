package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TypeSpecimen: ImageVector
    get() {
        if (_TypeSpecimen != null) {
            return _TypeSpecimen!!
        }
        _TypeSpecimen = ImageVector.Builder(
            name = "TypeSpecimen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(13f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(4f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2f)
                horizontalLineTo(8f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-3.54f, 12.01f)
                lineToRelative(-0.63f, -1.82f)
                horizontalLineTo(12.2f)
                lineToRelative(-0.65f, 1.82f)
                arcToRelative(0.725f, 0.725f, 0f, true, true, -1.36f, -0.5f)
                lineToRelative(2.73f, -7.27f)
                curveToRelative(0.16f, -0.44f, 0.6f, -0.74f, 1.08f, -0.74f)
                curveToRelative(0.48f, 0f, 0.92f, 0.3f, 1.09f, 0.75f)
                lineToRelative(2.73f, 7.27f)
                curveToRelative(0.18f, 0.47f, -0.17f, 0.98f, -0.68f, 0.98f)
                curveToRelative(-0.31f, 0f, -0.58f, -0.19f, -0.68f, -0.49f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.96f, 7.17f)
                lineToRelative(-1.31f, 3.72f)
                horizontalLineToRelative(2.69f)
                lineToRelative(-1.3f, -3.72f)
                close()
            }
        }.build()
        return _TypeSpecimen!!
    }

@Suppress("ObjectPropertyName")
private var _TypeSpecimen: ImageVector? = null
