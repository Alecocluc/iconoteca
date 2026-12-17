package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PushPin: ImageVector
    get() {
        if (_PushPin != null) {
            return _PushPin!!
        }
        _PushPin = ImageVector.Builder(
            name = "PushPin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(14f, 4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, -0.35f, 2.14f, -1f, 3f)
                horizontalLineToRelative(6f)
                curveToRelative(-0.63f, -0.84f, -1f, -1.88f, -1f, -3f)
                verticalLineTo(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 12f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                verticalLineTo(4f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(7f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.66f, -1.34f, 3f, -3f, 3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5.97f)
                verticalLineToRelative(7f)
                lineToRelative(1f, 1f)
                lineToRelative(1f, -1f)
                verticalLineToRelative(-7f)
                horizontalLineTo(19f)
                verticalLineToRelative(-2f)
                close()
                moveTo(9f, 12f)
                curveToRelative(0.65f, -0.86f, 1f, -1.9f, 1f, -3f)
                verticalLineTo(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.12f, 0.37f, 2.16f, 1f, 3f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _PushPin!!
    }

@Suppress("ObjectPropertyName")
private var _PushPin: ImageVector? = null
