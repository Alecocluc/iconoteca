package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Diversity3: ImageVector
    get() {
        if (_Diversity3 != null) {
            return _Diversity3!!
        }
        _Diversity3 = ImageVector.Builder(
            name = "Diversity3",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.32f, 13.01f)
                curveToRelative(0.96f, 0.02f, 1.85f, 0.5f, 2.45f, 1.34f)
                arcTo(3.961f, 3.961f, 0f, false, false, 12f, 16f)
                curveToRelative(1.29f, 0f, 2.5f, -0.62f, 3.23f, -1.66f)
                curveToRelative(0.6f, -0.84f, 1.49f, -1.32f, 2.45f, -1.34f)
                curveToRelative(-0.72f, -1.22f, -3.6f, -2f, -5.68f, -2f)
                curveToRelative(-2.07f, 0f, -4.96f, 0.78f, -5.68f, 2.01f)
                close()
                moveTo(4f, 13f)
                curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
                reflectiveCurveTo(5.66f, 7f, 4f, 7f)
                reflectiveCurveToRelative(-3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                close()
                moveToRelative(16f, 0f)
                curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
                reflectiveCurveToRelative(-1.34f, -3f, -3f, -3f)
                reflectiveCurveToRelative(-3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                close()
                moveToRelative(-8f, -3f)
                curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
                reflectiveCurveToRelative(-1.34f, -3f, -3f, -3f)
                reflectiveCurveToRelative(-3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 14f)
                horizontalLineToRelative(-3.27f)
                curveToRelative(-0.77f, 0f, -1.35f, 0.45f, -1.68f, 0.92f)
                curveToRelative(-0.04f, 0.06f, -1.36f, 2.08f, -4.05f, 2.08f)
                curveToRelative(-1.43f, 0f, -3.03f, -0.64f, -4.05f, -2.08f)
                curveToRelative(-0.39f, -0.55f, -1f, -0.92f, -1.68f, -0.92f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(5f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1.26f)
                curveToRelative(1.15f, 0.8f, 2.54f, 1.26f, 4f, 1.26f)
                reflectiveCurveToRelative(2.85f, -0.46f, 4f, -1.26f)
                verticalLineTo(19f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(5f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
            }
        }.build()
        return _Diversity3!!
    }

@Suppress("ObjectPropertyName")
private var _Diversity3: ImageVector? = null
