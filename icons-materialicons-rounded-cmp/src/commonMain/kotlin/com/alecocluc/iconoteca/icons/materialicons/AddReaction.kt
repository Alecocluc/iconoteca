package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AddReaction: ImageVector
    get() {
        if (_AddReaction != null) {
            return _AddReaction!!
        }
        _AddReaction = ImageVector.Builder(
            name = "AddReaction",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineTo(5f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(1f)
                verticalLineTo(2f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                close()
                moveToRelative(-2.48f, 4.95f)
                curveToRelative(0.31f, 0.96f, 0.48f, 1.99f, 0.48f, 3.05f)
                curveToRelative(0f, 5.52f, -4.48f, 10f, -10f, 10f)
                reflectiveCurveTo(2f, 17.52f, 2f, 12f)
                reflectiveCurveTo(6.48f, 2f, 12f, 2f)
                curveToRelative(1.5f, 0f, 2.92f, 0.34f, 4.2f, 0.94f)
                curveToRelative(-0.12f, 0.33f, -0.2f, 0.68f, -0.2f, 1.06f)
                curveToRelative(0f, 1.35f, 0.9f, 2.5f, 2.13f, 2.87f)
                arcTo(3.003f, 3.003f, 0f, false, false, 21f, 9f)
                curveToRelative(0.18f, 0f, 0.35f, -0.02f, 0.52f, -0.05f)
                close()
                moveTo(7f, 9.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                reflectiveCurveToRelative(1.5f, -0.67f, 1.5f, -1.5f)
                reflectiveCurveTo(9.33f, 8f, 8.5f, 8f)
                reflectiveCurveTo(7f, 8.67f, 7f, 9.5f)
                close()
                moveToRelative(9.31f, 4.5f)
                horizontalLineTo(7.69f)
                curveToRelative(-0.38f, 0f, -0.63f, 0.42f, -0.44f, 0.75f)
                curveToRelative(0.95f, 1.64f, 2.72f, 2.75f, 4.75f, 2.75f)
                reflectiveCurveToRelative(3.8f, -1.11f, 4.75f, -2.75f)
                arcToRelative(0.503f, 0.503f, 0f, false, false, -0.44f, -0.75f)
                close()
                moveTo(17f, 9.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                reflectiveCurveTo(14f, 8.67f, 14f, 9.5f)
                reflectiveCurveToRelative(0.67f, 1.5f, 1.5f, 1.5f)
                reflectiveCurveToRelative(1.5f, -0.67f, 1.5f, -1.5f)
                close()
            }
        }.build()
        return _AddReaction!!
    }

@Suppress("ObjectPropertyName")
private var _AddReaction: ImageVector? = null
