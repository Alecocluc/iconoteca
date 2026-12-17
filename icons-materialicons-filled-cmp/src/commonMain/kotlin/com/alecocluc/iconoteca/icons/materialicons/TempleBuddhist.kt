package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.TempleBuddhist: ImageVector
    get() {
        if (_TempleBuddhist != null) {
            return _TempleBuddhist!!
        }
        _TempleBuddhist = ImageVector.Builder(
            name = "TempleBuddhist",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 9.02f)
                curveToRelative(0f, 1.09f, -0.89f, 1.98f, -1.98f, 1.98f)
                horizontalLineTo(4.98f)
                curveTo(3.89f, 11f, 3f, 10.11f, 3f, 9.02f)
                horizontalLineTo(1f)
                curveToRelative(0f, 1.86f, 1.28f, 3.4f, 3f, 3.84f)
                verticalLineTo(22f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-9.14f)
                curveToRelative(0.55f, -0.14f, 3f, -1.04f, 3f, -3.86f)
                lineToRelative(-2f, 0.02f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 8.86f)
                verticalLineTo(10f)
                horizontalLineToRelative(12f)
                verticalLineTo(8.86f)
                curveToRelative(0.55f, -0.14f, 3f, -1.04f, 3f, -3.86f)
                lineToRelative(-2f, 0.02f)
                curveTo(19f, 6.11f, 18.11f, 7f, 17.02f, 7f)
                horizontalLineTo(6.98f)
                curveTo(5.89f, 7f, 5f, 6.11f, 5f, 5.02f)
                horizontalLineTo(3f)
                curveToRelative(0f, 1.85f, 1.28f, 3.4f, 3f, 3.84f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 1f)
                lineTo(8.25f, 6f)
                horizontalLineToRelative(7.5f)
                close()
            }
        }.build()
        return _TempleBuddhist!!
    }

@Suppress("ObjectPropertyName")
private var _TempleBuddhist: ImageVector? = null
