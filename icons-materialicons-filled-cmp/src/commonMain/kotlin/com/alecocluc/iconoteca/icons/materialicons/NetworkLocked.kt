package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.NetworkLocked: ImageVector
    get() {
        if (_NetworkLocked != null) {
            return _NetworkLocked!!
        }
        _NetworkLocked = ImageVector.Builder(
            name = "NetworkLocked",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.5f, 10f)
                curveToRelative(0.17f, 0f, 0.33f, 0.03f, 0.5f, 0.05f)
                verticalLineTo(1f)
                lineTo(1f, 20f)
                horizontalLineToRelative(13f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.89f, 0.39f, -1.68f, 1f, -2.23f)
                verticalLineToRelative(-0.27f)
                curveToRelative(0f, -2.48f, 2.02f, -4.5f, 4.5f, -4.5f)
                close()
                moveToRelative(2.5f, 6f)
                verticalLineToRelative(-1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                verticalLineTo(16f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(5f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(-1f, 0f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(16f)
                close()
            }
        }.build()
        return _NetworkLocked!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkLocked: ImageVector? = null
