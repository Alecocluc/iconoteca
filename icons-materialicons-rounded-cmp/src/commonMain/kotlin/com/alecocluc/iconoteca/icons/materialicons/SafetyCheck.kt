package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SafetyCheck: ImageVector
    get() {
        if (_SafetyCheck != null) {
            return _SafetyCheck!!
        }
        _SafetyCheck = ImageVector.Builder(
            name = "SafetyCheck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.3f, 2.26f)
                lineToRelative(-6f, 2.25f)
                curveTo(4.52f, 4.81f, 4f, 5.55f, 4f, 6.39f)
                verticalLineToRelative(4.7f)
                curveToRelative(0f, 4.83f, 3.13f, 9.37f, 7.43f, 10.75f)
                curveToRelative(0.37f, 0.12f, 0.77f, 0.12f, 1.14f, 0f)
                curveToRelative(4.3f, -1.38f, 7.43f, -5.91f, 7.43f, -10.75f)
                verticalLineToRelative(-4.7f)
                arcToRelative(2f, 2f, 0f, false, false, -1.3f, -1.87f)
                lineToRelative(-6f, -2.25f)
                curveToRelative(-0.45f, -0.18f, -0.95f, -0.18f, -1.4f, -0.01f)
                close()
                moveTo(12f, 17f)
                curveToRelative(-2.76f, 0f, -5f, -2.24f, -5f, -5f)
                reflectiveCurveToRelative(2.24f, -5f, 5f, -5f)
                reflectiveCurveToRelative(5f, 2.24f, 5f, 5f)
                reflectiveCurveToRelative(-2.24f, 5f, -5f, 5f)
                close()
                moveToRelative(2f, -3f)
                curveToRelative(-0.2f, 0.2f, -0.51f, 0.2f, -0.71f, 0f)
                lineToRelative(-1.65f, -1.65f)
                arcToRelative(0.51f, 0.51f, 0f, false, true, -0.15f, -0.35f)
                verticalLineTo(9.5f)
                curveToRelative(0.01f, -0.28f, 0.23f, -0.5f, 0.51f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2.29f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0f, 0.71f)
                close()
            }
        }.build()
        return _SafetyCheck!!
    }

@Suppress("ObjectPropertyName")
private var _SafetyCheck: ImageVector? = null
