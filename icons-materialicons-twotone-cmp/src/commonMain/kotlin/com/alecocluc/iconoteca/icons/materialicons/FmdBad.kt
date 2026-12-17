package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FmdBad: ImageVector
    get() {
        if (_FmdBad != null) {
            return _FmdBad!!
        }
        _FmdBad = ImageVector.Builder(
            name = "FmdBad",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 15f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(1f, -9f)
                curveToRelative(-4.2f, 0f, -8f, 3.22f, -8f, 8.2f)
                curveToRelative(0f, 3.32f, 2.67f, 7.25f, 8f, 11.8f)
                curveToRelative(5.33f, -4.55f, 8f, -8.48f, 8f, -11.8f)
                curveTo(20f, 5.22f, 16.2f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 17.33f)
                curveToRelative(-4.05f, -3.7f, -6f, -6.79f, -6f, -9.14f)
                curveTo(6f, 6.57f, 8.65f, 4f, 12f, 4f)
                reflectiveCurveToRelative(6f, 2.57f, 6f, 6.2f)
                curveToRelative(0f, 2.34f, -1.95f, 5.44f, -6f, 9.13f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 19.33f)
                curveToRelative(4.05f, -3.7f, 6f, -6.79f, 6f, -9.14f)
                curveTo(18f, 6.57f, 15.35f, 4f, 12f, 4f)
                reflectiveCurveToRelative(-6f, 2.57f, -6f, 6.2f)
                curveToRelative(0f, 2.34f, 1.95f, 5.44f, 6f, 9.13f)
                close()
                moveTo(11f, 6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, 7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _FmdBad!!
    }

@Suppress("ObjectPropertyName")
private var _FmdBad: ImageVector? = null
