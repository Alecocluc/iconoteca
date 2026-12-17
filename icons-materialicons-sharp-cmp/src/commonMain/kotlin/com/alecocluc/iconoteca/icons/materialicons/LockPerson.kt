package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.LockPerson: ImageVector
    get() {
        if (_LockPerson != null) {
            return _LockPerson!!
        }
        _LockPerson = ImageVector.Builder(
            name = "LockPerson",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.43f, 11.18f)
                curveToRelative(1.26f, -0.29f, 2.47f, -0.21f, 3.57f, 0.12f)
                verticalLineTo(8f)
                horizontalLineToRelative(-3f)
                verticalLineTo(6.22f)
                curveToRelative(0f, -2.61f, -1.91f, -4.94f, -4.51f, -5.19f)
                arcTo(4.995f, 4.995f, 0f, false, false, 7f, 6f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(8.26f)
                arcToRelative(7.001f, 7.001f, 0f, false, true, -1.15f, -5.27f)
                curveToRelative(0.49f, -2.73f, 2.63f, -4.94f, 5.32f, -5.55f)
                close()
                moveTo(8.9f, 6f)
                curveToRelative(0f, -1.71f, 1.39f, -3.1f, 3.1f, -3.1f)
                reflectiveCurveToRelative(3.1f, 1.39f, 3.1f, 3.1f)
                verticalLineToRelative(2f)
                horizontalLineTo(8.9f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 13f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                reflectiveCurveToRelative(-2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(0f, 2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(18.83f, 18f, 18f, 18f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                close()
                moveToRelative(0f, 6f)
                curveToRelative(-1.03f, 0f, -1.94f, -0.52f, -2.48f, -1.32f)
                curveToRelative(0.73f, -0.42f, 1.57f, -0.68f, 2.48f, -0.68f)
                reflectiveCurveToRelative(1.75f, 0.26f, 2.48f, 0.68f)
                curveToRelative(-0.54f, 0.8f, -1.45f, 1.32f, -2.48f, 1.32f)
                close()
            }
        }.build()
        return _LockPerson!!
    }

@Suppress("ObjectPropertyName")
private var _LockPerson: ImageVector? = null
