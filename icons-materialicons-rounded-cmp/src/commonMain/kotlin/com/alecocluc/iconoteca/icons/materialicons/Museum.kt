package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Museum: ImageVector
    get() {
        if (_Museum != null) {
            return _Museum!!
        }
        _Museum = ImageVector.Builder(
            name = "Museum",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.5f, 11f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineTo(9.26f)
                curveToRelative(0f, -0.16f, -0.08f, -0.32f, -0.21f, -0.41f)
                lineTo(12.57f, 2.4f)
                curveToRelative(-0.34f, -0.24f, -0.8f, -0.24f, -1.15f, 0f)
                lineTo(2.21f, 8.85f)
                curveToRelative(-0.13f, 0.09f, -0.21f, 0.25f, -0.21f, 0.41f)
                verticalLineToRelative(1.24f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(9f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(18f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-9f)
                horizontalLineToRelative(1.5f)
                close()
                moveTo(16f, 17f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-3f)
                lineToRelative(-1.17f, 1.75f)
                arcToRelative(1f, 1f, 0f, false, true, -1.66f, 0f)
                lineTo(10f, 14f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-4.7f)
                arcToRelative(1.297f, 1.297f, 0f, false, true, 2.38f, -0.72f)
                lineTo(12f, 14f)
                lineToRelative(1.61f, -2.42f)
                curveToRelative(0.25f, -0.36f, 0.65f, -0.58f, 1.09f, -0.58f)
                curveToRelative(0.72f, 0f, 1.3f, 0.58f, 1.3f, 1.3f)
                verticalLineTo(17f)
                close()
            }
        }.build()
        return _Museum!!
    }

@Suppress("ObjectPropertyName")
private var _Museum: ImageVector? = null
