package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Interests: ImageVector
    get() {
        if (_Interests != null) {
            return _Interests!!
        }
        _Interests = ImageVector.Builder(
            name = "Interests",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.02f, 13f)
                curveToRelative(-2.21f, 0f, -4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                close()
                moveTo(13f, 14f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                close()
                moveTo(6.13f, 3.57f)
                lineToRelative(-3.3f, 5.94f)
                curveToRelative(-0.37f, 0.67f, 0.11f, 1.49f, 0.87f, 1.49f)
                horizontalLineToRelative(6.6f)
                curveToRelative(0.76f, 0f, 1.24f, -0.82f, 0.87f, -1.49f)
                lineToRelative(-3.3f, -5.94f)
                arcToRelative(0.997f, 0.997f, 0f, false, false, -1.74f, 0f)
                close()
                moveTo(19.25f, 2.5f)
                curveToRelative(-1.06f, 0f, -1.81f, 0.56f, -2.25f, 1.17f)
                curveToRelative(-0.44f, -0.61f, -1.19f, -1.17f, -2.25f, -1.17f)
                curveTo(13.19f, 2.5f, 12f, 3.78f, 12f, 5.25f)
                curveToRelative(0f, 1.83f, 2.03f, 3.17f, 4.35f, 5.18f)
                arcToRelative(1f, 1f, 0f, false, false, 1.3f, 0f)
                curveTo(19.97f, 8.42f, 22f, 7.08f, 22f, 5.25f)
                curveToRelative(0f, -1.47f, -1.19f, -2.75f, -2.75f, -2.75f)
                close()
            }
        }.build()
        return _Interests!!
    }

@Suppress("ObjectPropertyName")
private var _Interests: ImageVector? = null
