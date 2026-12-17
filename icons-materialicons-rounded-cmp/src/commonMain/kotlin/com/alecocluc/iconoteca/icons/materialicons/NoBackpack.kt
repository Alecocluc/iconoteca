package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NoBackpack: ImageVector
    get() {
        if (_NoBackpack != null) {
            return _NoBackpack!!
        }
        _NoBackpack = ImageVector.Builder(
            name = "NoBackpack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.98f, 4.15f)
                curveToRelative(0.01f, 0f, 0.01f, -0.01f, 0.02f, -0.01f)
                verticalLineTo(3.5f)
                curveTo(7f, 2.67f, 7.67f, 2f, 8.5f, 2f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.64f)
                curveToRelative(1.72f, 0.45f, 3f, 2f, 3f, 3.86f)
                verticalLineToRelative(9.17f)
                lineToRelative(-2.03f, -2.03f)
                curveToRelative(0.01f, -0.05f, 0.03f, -0.09f, 0.03f, -0.14f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-2.17f)
                lineTo(6.98f, 4.15f)
                close()
                moveTo(20.49f, 21.9f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-0.14f, -0.14f)
                curveToRelative(-0.29f, 0.15f, -0.6f, 0.24f, -0.94f, 0.24f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.36f, 0.06f, -0.69f, 0.15f, -1.02f)
                lineTo(2.1f, 4.93f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(16.97f, 16.97f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.02f, 0.01f, 1.41f)
                close()
                moveTo(11.17f, 14f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(7f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4.17f)
                close()
            }
        }.build()
        return _NoBackpack!!
    }

@Suppress("ObjectPropertyName")
private var _NoBackpack: ImageVector? = null
