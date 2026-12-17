package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ChangeCircle: ImageVector
    get() {
        if (_ChangeCircle != null) {
            return _ChangeCircle!!
        }
        _ChangeCircle = ImageVector.Builder(
            name = "ChangeCircle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                curveToRelative(4.41f, 0f, 8f, 3.59f, 8f, 8f)
                reflectiveCurveToRelative(-3.59f, 8f, -8f, 8f)
                reflectiveCurveToRelative(-8f, -3.59f, -8f, -8f)
                reflectiveCurveToRelative(3.59f, -8f, 8f, -8f)
                moveToRelative(0.06f, 9.34f)
                verticalLineToRelative(2.14f)
                arcToRelative(3.46f, 3.46f, 0f, false, true, -2.54f, -1.01f)
                curveToRelative(-1.12f, -1.12f, -1.3f, -2.8f, -0.59f, -4.13f)
                lineToRelative(-1.1f, -1.1f)
                curveToRelative(-1.28f, 1.94f, -1.07f, 4.59f, 0.64f, 6.29f)
                arcTo(4.95f, 4.95f, 0f, false, false, 12f, 17f)
                horizontalLineToRelative(0.06f)
                verticalLineToRelative(2f)
                lineToRelative(2.83f, -2.83f)
                lineToRelative(-2.83f, -2.83f)
                close()
                moveToRelative(3.48f, -4.88f)
                curveToRelative(-0.99f, -0.99f, -2.3f, -1.46f, -3.6f, -1.45f)
                verticalLineTo(5f)
                lineTo(9.11f, 7.83f)
                lineToRelative(2.83f, 2.83f)
                verticalLineTo(8.51f)
                horizontalLineTo(12f)
                curveToRelative(0.9f, 0f, 1.79f, 0.34f, 2.48f, 1.02f)
                curveToRelative(1.12f, 1.12f, 1.3f, 2.8f, 0.59f, 4.13f)
                lineToRelative(1.1f, 1.1f)
                arcToRelative(5.032f, 5.032f, 0f, false, false, -0.63f, -6.3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4f)
                curveToRelative(4.41f, 0f, 8f, 3.59f, 8f, 8f)
                reflectiveCurveToRelative(-3.59f, 8f, -8f, 8f)
                reflectiveCurveToRelative(-8f, -3.59f, -8f, -8f)
                reflectiveCurveToRelative(3.59f, -8f, 8f, -8f)
                moveToRelative(0f, -2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0.06f, 11.34f)
                verticalLineToRelative(2.14f)
                arcToRelative(3.46f, 3.46f, 0f, false, true, -2.54f, -1.01f)
                curveToRelative(-1.12f, -1.12f, -1.3f, -2.8f, -0.59f, -4.13f)
                lineToRelative(-1.1f, -1.1f)
                curveToRelative(-1.28f, 1.94f, -1.07f, 4.59f, 0.64f, 6.29f)
                arcTo(4.95f, 4.95f, 0f, false, false, 12f, 17f)
                horizontalLineToRelative(0.06f)
                verticalLineToRelative(2f)
                lineToRelative(2.83f, -2.83f)
                lineToRelative(-2.83f, -2.83f)
                close()
                moveToRelative(3.48f, -4.88f)
                curveToRelative(-0.99f, -0.99f, -2.3f, -1.46f, -3.6f, -1.45f)
                verticalLineTo(5f)
                lineTo(9.11f, 7.83f)
                lineToRelative(2.83f, 2.83f)
                verticalLineTo(8.51f)
                horizontalLineTo(12f)
                curveToRelative(0.9f, 0f, 1.79f, 0.34f, 2.48f, 1.02f)
                curveToRelative(1.12f, 1.12f, 1.3f, 2.8f, 0.59f, 4.13f)
                lineToRelative(1.1f, 1.1f)
                arcToRelative(5.032f, 5.032f, 0f, false, false, -0.63f, -6.3f)
                close()
            }
        }.build()
        return _ChangeCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ChangeCircle: ImageVector? = null
