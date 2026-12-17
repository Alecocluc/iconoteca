package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.JoinFull: ImageVector
    get() {
        if (_JoinFull != null) {
            return _JoinFull!!
        }
        _JoinFull = ImageVector.Builder(
            name = "JoinFull",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 12f)
                arcToRelative(3f, 5.74f, 0f, true, false, 6f, 0f)
                arcToRelative(3f, 5.74f, 0f, true, false, -6f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 12f)
                curveToRelative(0f, -0.97f, 0.23f, -4.16f, 3.03f, -6.5f)
                curveTo(9.75f, 5.19f, 8.9f, 5f, 8f, 5f)
                curveToRelative(-3.86f, 0f, -7f, 3.14f, -7f, 7f)
                reflectiveCurveToRelative(3.14f, 7f, 7f, 7f)
                curveToRelative(0.9f, 0f, 1.75f, -0.19f, 2.53f, -0.5f)
                curveToRelative(-2.8f, -2.34f, -3.03f, -5.53f, -3.03f, -6.5f)
                close()
                moveTo(16f, 5f)
                curveToRelative(-0.9f, 0f, -1.75f, 0.19f, -2.53f, 0.5f)
                curveToRelative(2.8f, 2.34f, 3.03f, 5.53f, 3.03f, 6.5f)
                curveToRelative(0f, 0.97f, -0.23f, 4.16f, -3.03f, 6.5f)
                curveToRelative(0.78f, 0.31f, 1.63f, 0.5f, 2.53f, 0.5f)
                curveToRelative(3.86f, 0f, 7f, -3.14f, 7f, -7f)
                reflectiveCurveToRelative(-3.14f, -7f, -7f, -7f)
                close()
            }
        }.build()
        return _JoinFull!!
    }

@Suppress("ObjectPropertyName")
private var _JoinFull: ImageVector? = null
