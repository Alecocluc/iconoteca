package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AddLocationAlt: ImageVector
    get() {
        if (_AddLocationAlt != null) {
            return _AddLocationAlt!!
        }
        _AddLocationAlt = ImageVector.Builder(
            name = "AddLocationAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(14f, 4.8f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(1.41f)
                curveToRelative(0.06f, 0.39f, 0.09f, 0.79f, 0.09f, 1.2f)
                curveToRelative(0f, 2.57f, -2.1f, 5.79f, -6.16f, 9.51f)
                lineToRelative(-0.34f, 0.3f)
                lineToRelative(-0.34f, -0.31f)
                curveTo(7.6f, 16.99f, 5.5f, 13.77f, 5.5f, 11.2f)
                curveToRelative(0f, -3.84f, 2.82f, -6.7f, 6.5f, -6.7f)
                curveToRelative(0.7f, 0f, 1.37f, 0.1f, 2f, 0.3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 1f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-2f)
                verticalLineTo(6f)
                horizontalLineToRelative(-3f)
                verticalLineTo(4f)
                horizontalLineToRelative(3f)
                verticalLineTo(1f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-8f, 12f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
                moveToRelative(2f, -9.75f)
                verticalLineToRelative(2.08f)
                curveToRelative(-0.62f, -0.22f, -1.3f, -0.33f, -2f, -0.33f)
                curveToRelative(-3.35f, 0f, -6f, 2.57f, -6f, 6.2f)
                curveToRelative(0f, 2.34f, 1.95f, 5.44f, 6f, 9.14f)
                curveToRelative(4.05f, -3.7f, 6f, -6.79f, 6f, -9.14f)
                curveToRelative(0f, -0.41f, -0.03f, -0.81f, -0.1f, -1.2f)
                horizontalLineToRelative(2.02f)
                curveToRelative(0.05f, 0.39f, 0.08f, 0.79f, 0.08f, 1.2f)
                curveToRelative(0f, 3.32f, -2.67f, 7.25f, -8f, 11.8f)
                curveToRelative(-5.33f, -4.55f, -8f, -8.48f, -8f, -11.8f)
                curveTo(4f, 6.22f, 7.8f, 3f, 12f, 3f)
                curveToRelative(0.68f, 0f, 1.35f, 0.08f, 2f, 0.25f)
                close()
            }
        }.build()
        return _AddLocationAlt!!
    }

@Suppress("ObjectPropertyName")
private var _AddLocationAlt: ImageVector? = null
