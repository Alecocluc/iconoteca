package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Forest: ImageVector
    get() {
        if (_Forest != null) {
            return _Forest!!
        }
        _Forest = ImageVector.Builder(
            name = "Forest",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.14f, 12f)
                horizontalLineToRelative(-0.06f)
                curveToRelative(0.81f, 0f, 1.28f, -0.91f, 0.82f, -1.57f)
                lineTo(9.82f, 3.17f)
                arcToRelative(1f, 1f, 0f, false, false, -1.64f, 0f)
                lineTo(3.1f, 10.43f)
                curveToRelative(-0.46f, 0.66f, 0.01f, 1.57f, 0.82f, 1.57f)
                horizontalLineToRelative(-0.06f)
                lineTo(0.99f, 16.46f)
                curveToRelative(-0.43f, 0.66f, 0.05f, 1.54f, 0.84f, 1.54f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(5.17f)
                curveToRelative(0.79f, 0f, 1.27f, -0.88f, 0.84f, -1.54f)
                lineTo(14.14f, 12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.01f, 16.46f)
                lineTo(20.14f, 12f)
                horizontalLineToRelative(-0.06f)
                curveToRelative(0.81f, 0f, 1.28f, -0.91f, 0.82f, -1.57f)
                lineToRelative(-5.08f, -7.26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.64f, 0f)
                lineToRelative(-1.57f, 2.24f)
                lineToRelative(3.11f, 4.44f)
                arcToRelative(2.004f, 2.004f, 0f, false, true, -0.16f, 2.5f)
                lineToRelative(2.29f, 3.57f)
                curveToRelative(0.4f, 0.62f, 0.42f, 1.4f, 0.07f, 2.04f)
                curveToRelative(-0.01f, 0.02f, -0.02f, 0.03f, -0.03f, 0.04f)
                horizontalLineToRelative(4.28f)
                curveToRelative(0.79f, 0f, 1.27f, -0.88f, 0.84f, -1.54f)
                close()
                moveTo(13f, 20f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _Forest!!
    }

@Suppress("ObjectPropertyName")
private var _Forest: ImageVector? = null
