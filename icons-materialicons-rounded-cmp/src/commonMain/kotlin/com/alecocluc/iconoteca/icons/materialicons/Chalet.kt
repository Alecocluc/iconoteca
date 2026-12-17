package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Chalet: ImageVector
    get() {
        if (_Chalet != null) {
            return _Chalet!!
        }
        _Chalet = ImageVector.Builder(
            name = "Chalet",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 15f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-3.67f)
                lineToRelative(-0.38f, 0.38f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, -1.41f)
                lineTo(9.3f, 8.21f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                lineToRelative(6.09f, 6.09f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, 1.41f)
                lineToRelative(-0.39f, -0.38f)
                verticalLineTo(19f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(7.5f, -7.5f)
                verticalLineToRelative(0.89f)
                lineToRelative(-1.08f, 1.08f)
                curveToRelative(-0.18f, 0.18f, -0.21f, 0.48f, -0.05f, 0.69f)
                curveToRelative(0.19f, 0.23f, 0.53f, 0.24f, 0.74f, 0.04f)
                lineToRelative(0.39f, -0.39f)
                verticalLineToRelative(0.69f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                reflectiveCurveToRelative(0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineToRelative(-0.69f)
                lineToRelative(0.39f, 0.39f)
                curveToRelative(0.21f, 0.21f, 0.55f, 0.19f, 0.74f, -0.04f)
                curveToRelative(0.17f, -0.2f, 0.14f, -0.5f, -0.05f, -0.69f)
                lineTo(18.5f, 8.39f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(0.89f)
                lineToRelative(1.08f, 1.08f)
                curveToRelative(0.18f, 0.18f, 0.48f, 0.21f, 0.69f, 0.05f)
                curveToRelative(0.23f, -0.19f, 0.24f, -0.53f, 0.04f, -0.74f)
                lineToRelative(-0.39f, -0.39f)
                horizontalLineToRelative(0.69f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                reflectiveCurveToRelative(-0.22f, -0.5f, -0.5f, -0.5f)
                horizontalLineToRelative(-0.69f)
                lineToRelative(0.39f, -0.39f)
                curveToRelative(0.21f, -0.21f, 0.19f, -0.55f, -0.04f, -0.74f)
                curveToRelative(-0.2f, -0.17f, -0.5f, -0.14f, -0.69f, 0.05f)
                lineTo(19.39f, 6.5f)
                horizontalLineToRelative(-0.89f)
                verticalLineToRelative(-0.89f)
                lineToRelative(1.08f, -1.08f)
                curveToRelative(0.18f, -0.18f, 0.21f, -0.48f, 0.05f, -0.69f)
                arcToRelative(0.506f, 0.506f, 0f, false, false, -0.74f, -0.04f)
                lineToRelative(-0.39f, 0.39f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                reflectiveCurveToRelative(-0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineToRelative(0.69f)
                lineToRelative(-0.39f, -0.39f)
                arcToRelative(0.498f, 0.498f, 0f, false, false, -0.74f, 0.04f)
                curveToRelative(-0.17f, 0.2f, -0.14f, 0.5f, 0.05f, 0.69f)
                lineToRelative(1.08f, 1.08f)
                verticalLineToRelative(0.89f)
                horizontalLineToRelative(-0.89f)
                lineToRelative(-1.08f, -1.08f)
                arcToRelative(0.531f, 0.531f, 0f, false, false, -0.69f, -0.05f)
                curveToRelative(-0.23f, 0.19f, -0.24f, 0.53f, -0.04f, 0.74f)
                lineToRelative(0.39f, 0.39f)
                horizontalLineToRelative(-0.69f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(0.69f)
                lineToRelative(-0.39f, 0.39f)
                curveToRelative(-0.21f, 0.21f, -0.19f, 0.55f, 0.04f, 0.74f)
                curveToRelative(0.2f, 0.17f, 0.5f, 0.14f, 0.69f, -0.05f)
                lineToRelative(1.08f, -1.08f)
                horizontalLineToRelative(0.89f)
                close()
            }
        }.build()
        return _Chalet!!
    }

@Suppress("ObjectPropertyName")
private var _Chalet: ImageVector? = null
