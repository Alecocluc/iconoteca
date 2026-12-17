package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DatasetLinked: ImageVector
    get() {
        if (_DatasetLinked != null) {
            return _DatasetLinked!!
        }
        _DatasetLinked = ImageVector.Builder(
            name = "DatasetLinked",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.09f, 17f)
                horizontalLineTo(7f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(3.69f)
                curveToRelative(0.95f, -0.63f, 2.09f, -1f, 3.31f, -1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.34f, 0f, 0.67f, 0.04f, 1f, 0.09f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3.81f)
                curveTo(8.3f, 20.12f, 8f, 19.09f, 8f, 18f)
                curveToRelative(0f, -0.34f, 0.04f, -0.67f, 0.09f, -1f)
                close()
                moveTo(13f, 7f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                verticalLineTo(7f)
                close()
                moveTo(7f, 7f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(7f)
                verticalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.03f, 17.66f)
                curveToRelative(0.16f, -0.98f, 1.09f, -1.66f, 2.08f, -1.66f)
                horizontalLineTo(15f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-0.83f)
                curveToRelative(-2.09f, 0f, -3.95f, 1.53f, -4.15f, 3.61f)
                arcTo(3.998f, 3.998f, 0f, false, false, 14f, 22f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-1f)
                curveToRelative(-1.21f, 0f, -2.18f, -1.09f, -1.97f, -2.34f)
                close()
                moveToRelative(7.8f, -3.66f)
                horizontalLineTo(19f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(0.89f)
                curveToRelative(1f, 0f, 1.92f, 0.68f, 2.08f, 1.66f)
                curveToRelative(0.21f, 1.25f, -0.76f, 2.34f, -1.97f, 2.34f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(2.34f, 0f, 4.21f, -2.01f, 3.98f, -4.39f)
                curveToRelative(-0.2f, -2.08f, -2.06f, -3.61f, -4.15f, -3.61f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 19f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                close()
            }
        }.build()
        return _DatasetLinked!!
    }

@Suppress("ObjectPropertyName")
private var _DatasetLinked: ImageVector? = null
