package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Dify: ImageVector
    get() {
        if (_Dify != null) {
            return _Dify!!
        }
        _Dify = ImageVector.Builder(
            name = "Dify",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22.417f, 9.334f)
                lineToRelative(-1.333f, 4.333f)
                lineToRelative(-1.334f, -4.333f)
                horizontalLineToRelative(-1.583f)
                lineTo(20.1f, 14.94f)
                curveToRelative(0.2f, 0.583f, -0.14f, 1.06f, -0.756f, 1.06f)
                horizontalLineToRelative(-0.678f)
                verticalLineToRelative(1.334f)
                horizontalLineToRelative(0.996f)
                curveToRelative(0.869f, 0f, 1.65f, -0.55f, 1.945f, -1.367f)
                lineTo(24f, 9.334f)
                close()
                moveTo(2.833f, 6.667f)
                horizontalLineTo(0f)
                verticalLineToRelative(8.666f)
                horizontalLineToRelative(2.833f)
                curveToRelative(3.5f, 0f, 4.5f, -2f, 4.5f, -4.333f)
                reflectiveCurveToRelative(-1f, -4.334f, -4.5f, -4.334f)
                close()
                moveTo(2.866f, 14f)
                horizontalLineTo(1.6f)
                verticalLineTo(8f)
                horizontalLineToRelative(1.266f)
                curveToRelative(2.013f, 0f, 2.867f, 0.988f, 2.867f, 3f)
                reflectiveCurveToRelative(-0.854f, 3f, -2.867f, 3f)
                moveToRelative(11f, -5.267f)
                verticalLineToRelative(0.6f)
                horizontalLineToRelative(-1.532f)
                verticalLineToRelative(1.334f)
                horizontalLineToRelative(1.533f)
                verticalLineTo(14f)
                horizontalLineToRelative(-2.534f)
                verticalLineTo(9.334f)
                horizontalLineTo(8f)
                verticalLineToRelative(1.334f)
                horizontalLineToRelative(1.867f)
                verticalLineTo(14f)
                horizontalLineToRelative(-2.2f)
                verticalLineToRelative(1.334f)
                horizontalLineToRelative(10f)
                verticalLineTo(14f)
                horizontalLineToRelative(-2.332f)
                verticalLineToRelative(-3.333f)
                horizontalLineToRelative(2.333f)
                verticalLineTo(9.334f)
                horizontalLineToRelative(-2.333f)
                verticalLineTo(8f)
                horizontalLineToRelative(2.333f)
                verticalLineTo(6.667f)
                horizontalLineToRelative(-1.733f)
                arcToRelative(2.07f, 2.07f, 0f, false, false, -2.067f, 2.067f)
                close()
                moveToRelative(-3.266f, -0.2f)
                curveToRelative(0.681f, 0f, 0.933f, -0.417f, 0.933f, -0.933f)
                curveToRelative(0f, -0.515f, -0.252f, -0.933f, -0.933f, -0.933f)
                curveToRelative(-0.68f, 0f, -0.934f, 0.418f, -0.934f, 0.933f)
                reflectiveCurveToRelative(0.253f, 0.934f, 0.934f, 0.934f)
            }
        }.build()
        return _Dify!!
    }

@Suppress("ObjectPropertyName")
private var _Dify: ImageVector? = null
