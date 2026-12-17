package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ManageAccounts: ImageVector
    get() {
        if (_ManageAccounts != null) {
            return _ManageAccounts!!
        }
        _ManageAccounts = ImageVector.Builder(
            name = "ManageAccounts",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8f, 8f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(10f, 16f)
                curveToRelative(0f, -0.34f, 0.03f, -0.67f, 0.08f, -0.99f)
                curveToRelative(-0.03f, -0.01f, -0.05f, -0.01f, -0.08f, -0.01f)
                curveToRelative(-1.97f, 0f, -3.9f, 0.53f, -5.59f, 1.54f)
                curveToRelative(-0.25f, 0.14f, -0.41f, 0.46f, -0.41f, 0.81f)
                verticalLineTo(18f)
                horizontalLineToRelative(6.29f)
                curveToRelative(-0.19f, -0.63f, -0.29f, -1.3f, -0.29f, -2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 18f)
                verticalLineToRelative(-0.65f)
                curveToRelative(0f, -0.34f, 0.16f, -0.66f, 0.41f, -0.81f)
                curveTo(6.1f, 15.53f, 8.03f, 15f, 10f, 15f)
                curveToRelative(0.03f, 0f, 0.05f, 0f, 0.08f, 0.01f)
                curveToRelative(0.1f, -0.7f, 0.3f, -1.37f, 0.59f, -1.98f)
                curveToRelative(-0.22f, -0.02f, -0.44f, -0.03f, -0.67f, -0.03f)
                curveToRelative(-2.42f, 0f, -4.68f, 0.67f, -6.61f, 1.82f)
                curveToRelative(-0.88f, 0.52f, -1.39f, 1.5f, -1.39f, 2.53f)
                verticalLineTo(20f)
                horizontalLineToRelative(9.26f)
                curveToRelative(-0.42f, -0.6f, -0.75f, -1.28f, -0.97f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(6f, -6f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                close()
                moveToRelative(0f, -6f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(10.83f, 6.63f)
                lineToRelative(-1.45f, 0.49f)
                curveToRelative(-0.32f, -0.27f, -0.68f, -0.48f, -1.08f, -0.63f)
                lineTo(18f, 11f)
                horizontalLineToRelative(-2f)
                lineToRelative(-0.3f, 1.49f)
                curveToRelative(-0.4f, 0.15f, -0.76f, 0.36f, -1.08f, 0.63f)
                lineToRelative(-1.45f, -0.49f)
                lineToRelative(-1f, 1.73f)
                lineToRelative(1.14f, 1f)
                curveToRelative(-0.03f, 0.21f, -0.06f, 0.41f, -0.06f, 0.63f)
                reflectiveCurveToRelative(0.03f, 0.42f, 0.06f, 0.63f)
                lineToRelative(-1.14f, 1f)
                lineToRelative(1f, 1.73f)
                lineToRelative(1.45f, -0.49f)
                curveToRelative(0.32f, 0.27f, 0.68f, 0.48f, 1.08f, 0.63f)
                lineTo(16f, 21f)
                horizontalLineToRelative(2f)
                lineToRelative(0.3f, -1.49f)
                curveToRelative(0.4f, -0.15f, 0.76f, -0.36f, 1.08f, -0.63f)
                lineToRelative(1.45f, 0.49f)
                lineToRelative(1f, -1.73f)
                lineToRelative(-1.14f, -1f)
                curveToRelative(0.03f, -0.21f, 0.06f, -0.41f, 0.06f, -0.63f)
                reflectiveCurveToRelative(-0.03f, -0.42f, -0.06f, -0.63f)
                lineToRelative(1.14f, -1f)
                lineToRelative(-1f, -1.75f)
                close()
                moveTo(17f, 18f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
            }
        }.build()
        return _ManageAccounts!!
    }

@Suppress("ObjectPropertyName")
private var _ManageAccounts: ImageVector? = null
