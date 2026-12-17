package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Language: ImageVector
    get() {
        if (_Language != null) {
            return _Language!!
        }
        _Language = ImageVector.Builder(
            name = "Language",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5.08f, 8f)
                horizontalLineToRelative(2.95f)
                curveToRelative(0.32f, -1.25f, 0.78f, -2.45f, 1.38f, -3.56f)
                curveToRelative(-1.84f, 0.63f, -3.37f, 1.9f, -4.33f, 3.56f)
                close()
                moveToRelative(2.42f, 4f)
                curveToRelative(0f, -0.68f, 0.06f, -1.34f, 0.14f, -2f)
                horizontalLineTo(4.26f)
                curveToRelative(-0.16f, 0.64f, -0.26f, 1.31f, -0.26f, 2f)
                reflectiveCurveToRelative(0.1f, 1.36f, 0.26f, 2f)
                horizontalLineToRelative(3.38f)
                curveToRelative(-0.08f, -0.66f, -0.14f, -1.32f, -0.14f, -2f)
                close()
                moveToRelative(-2.42f, 4f)
                arcToRelative(7.987f, 7.987f, 0f, false, false, 4.33f, 3.56f)
                arcTo(15.65f, 15.65f, 0f, false, true, 8.03f, 16f)
                horizontalLineTo(5.08f)
                close()
                moveTo(12f, 4.04f)
                curveToRelative(-0.83f, 1.2f, -1.48f, 2.53f, -1.91f, 3.96f)
                horizontalLineToRelative(3.82f)
                curveToRelative(-0.43f, -1.43f, -1.08f, -2.76f, -1.91f, -3.96f)
                close()
                moveTo(18.92f, 8f)
                arcToRelative(8.03f, 8.03f, 0f, false, false, -4.33f, -3.56f)
                curveToRelative(0.6f, 1.11f, 1.06f, 2.31f, 1.38f, 3.56f)
                horizontalLineToRelative(2.95f)
                close()
                moveTo(12f, 19.96f)
                curveToRelative(0.83f, -1.2f, 1.48f, -2.53f, 1.91f, -3.96f)
                horizontalLineToRelative(-3.82f)
                curveToRelative(0.43f, 1.43f, 1.08f, 2.76f, 1.91f, 3.96f)
                close()
                moveToRelative(2.59f, -0.4f)
                arcTo(8.03f, 8.03f, 0f, false, false, 18.92f, 16f)
                horizontalLineToRelative(-2.95f)
                arcToRelative(15.65f, 15.65f, 0f, false, true, -1.38f, 3.56f)
                close()
                moveTo(19.74f, 10f)
                horizontalLineToRelative(-3.38f)
                curveToRelative(0.08f, 0.66f, 0.14f, 1.32f, 0.14f, 2f)
                reflectiveCurveToRelative(-0.06f, 1.34f, -0.14f, 2f)
                horizontalLineToRelative(3.38f)
                curveToRelative(0.16f, -0.64f, 0.26f, -1.31f, 0.26f, -2f)
                reflectiveCurveToRelative(-0.1f, -1.36f, -0.26f, -2f)
                close()
                moveTo(9.66f, 10f)
                curveToRelative(-0.09f, 0.65f, -0.16f, 1.32f, -0.16f, 2f)
                reflectiveCurveToRelative(0.07f, 1.34f, 0.16f, 2f)
                horizontalLineToRelative(4.68f)
                curveToRelative(0.09f, -0.66f, 0.16f, -1.32f, 0.16f, -2f)
                reflectiveCurveToRelative(-0.07f, -1.35f, -0.16f, -2f)
                horizontalLineTo(9.66f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.99f, 2f)
                curveTo(6.47f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.47f, 10f, 9.99f, 10f)
                curveTo(17.52f, 22f, 22f, 17.52f, 22f, 12f)
                reflectiveCurveTo(17.52f, 2f, 11.99f, 2f)
                close()
                moveToRelative(6.93f, 6f)
                horizontalLineToRelative(-2.95f)
                arcToRelative(15.65f, 15.65f, 0f, false, false, -1.38f, -3.56f)
                arcTo(8.03f, 8.03f, 0f, false, true, 18.92f, 8f)
                close()
                moveTo(12f, 4.04f)
                curveToRelative(0.83f, 1.2f, 1.48f, 2.53f, 1.91f, 3.96f)
                horizontalLineToRelative(-3.82f)
                curveToRelative(0.43f, -1.43f, 1.08f, -2.76f, 1.91f, -3.96f)
                close()
                moveTo(4.26f, 14f)
                curveTo(4.1f, 13.36f, 4f, 12.69f, 4f, 12f)
                reflectiveCurveToRelative(0.1f, -1.36f, 0.26f, -2f)
                horizontalLineToRelative(3.38f)
                curveToRelative(-0.08f, 0.66f, -0.14f, 1.32f, -0.14f, 2f)
                reflectiveCurveToRelative(0.06f, 1.34f, 0.14f, 2f)
                horizontalLineTo(4.26f)
                close()
                moveToRelative(0.82f, 2f)
                horizontalLineToRelative(2.95f)
                curveToRelative(0.32f, 1.25f, 0.78f, 2.45f, 1.38f, 3.56f)
                arcTo(7.987f, 7.987f, 0f, false, true, 5.08f, 16f)
                close()
                moveToRelative(2.95f, -8f)
                horizontalLineTo(5.08f)
                arcToRelative(7.987f, 7.987f, 0f, false, true, 4.33f, -3.56f)
                arcTo(15.65f, 15.65f, 0f, false, false, 8.03f, 8f)
                close()
                moveTo(12f, 19.96f)
                curveToRelative(-0.83f, -1.2f, -1.48f, -2.53f, -1.91f, -3.96f)
                horizontalLineToRelative(3.82f)
                curveToRelative(-0.43f, 1.43f, -1.08f, 2.76f, -1.91f, 3.96f)
                close()
                moveTo(14.34f, 14f)
                horizontalLineTo(9.66f)
                curveToRelative(-0.09f, -0.66f, -0.16f, -1.32f, -0.16f, -2f)
                reflectiveCurveToRelative(0.07f, -1.35f, 0.16f, -2f)
                horizontalLineToRelative(4.68f)
                curveToRelative(0.09f, 0.65f, 0.16f, 1.32f, 0.16f, 2f)
                reflectiveCurveToRelative(-0.07f, 1.34f, -0.16f, 2f)
                close()
                moveToRelative(0.25f, 5.56f)
                curveToRelative(0.6f, -1.11f, 1.06f, -2.31f, 1.38f, -3.56f)
                horizontalLineToRelative(2.95f)
                arcToRelative(8.03f, 8.03f, 0f, false, true, -4.33f, 3.56f)
                close()
                moveTo(16.36f, 14f)
                curveToRelative(0.08f, -0.66f, 0.14f, -1.32f, 0.14f, -2f)
                reflectiveCurveToRelative(-0.06f, -1.34f, -0.14f, -2f)
                horizontalLineToRelative(3.38f)
                curveToRelative(0.16f, 0.64f, 0.26f, 1.31f, 0.26f, 2f)
                reflectiveCurveToRelative(-0.1f, 1.36f, -0.26f, 2f)
                horizontalLineToRelative(-3.38f)
                close()
            }
        }.build()
        return _Language!!
    }

@Suppress("ObjectPropertyName")
private var _Language: ImageVector? = null
