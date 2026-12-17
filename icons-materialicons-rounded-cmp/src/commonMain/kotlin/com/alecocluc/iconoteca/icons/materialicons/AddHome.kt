package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AddHome: ImageVector
    get() {
        if (_AddHome != null) {
            return _AddHome!!
        }
        _AddHome = ImageVector.Builder(
            name = "AddHome",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.53f, 11.16f)
                curveToRelative(1.23f, -0.26f, 2.4f, -0.18f, 3.47f, 0.14f)
                verticalLineTo(10f)
                curveToRelative(0f, -0.63f, -0.3f, -1.22f, -0.8f, -1.6f)
                lineToRelative(-6f, -4.5f)
                arcToRelative(2.01f, 2.01f, 0f, false, false, -2.4f, 0f)
                lineToRelative(-6f, 4.5f)
                curveToRelative(-0.5f, 0.38f, -0.8f, 0.97f, -0.8f, 1.6f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5.68f)
                arcToRelative(6.915f, 6.915f, 0f, false, true, -0.55f, -4.35f)
                curveToRelative(0.52f, -2.72f, 2.69f, -4.91f, 5.4f, -5.49f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 13f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                reflectiveCurveToRelative(-2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(3f, 5.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(21f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(21f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _AddHome!!
    }

@Suppress("ObjectPropertyName")
private var _AddHome: ImageVector? = null
