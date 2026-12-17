package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Person2: ImageVector
    get() {
        if (_Person2 != null) {
            return _Person2!!
        }
        _Person2 = ImageVector.Builder(
            name = "Person2",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(13.9f, 7.59f)
                curveTo(13.74f, 6.67f, 12.94f, 6f, 12f, 6f)
                reflectiveCurveToRelative(-1.74f, 0.67f, -1.9f, 1.59f)
                lineTo(9.78f, 10f)
                horizontalLineToRelative(4.44f)
                lineToRelative(-0.32f, -2.41f)
                close()
                moveToRelative(3.58f, 8.75f)
                curveTo(16.29f, 15.73f, 14.37f, 15f, 12f, 15f)
                curveToRelative(-2.37f, 0f, -4.29f, 0.73f, -5.48f, 1.34f)
                curveToRelative(-0.32f, 0.16f, -0.52f, 0.5f, -0.52f, 0.88f)
                verticalLineTo(18f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.78f)
                curveToRelative(0f, -0.38f, -0.2f, -0.72f, -0.52f, -0.88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.39f, 14.56f)
                curveTo(16.71f, 13.7f, 14.53f, 13f, 12f, 13f)
                reflectiveCurveToRelative(-4.71f, 0.7f, -6.39f, 1.56f)
                arcTo(2.97f, 2.97f, 0f, false, false, 4f, 17.22f)
                verticalLineTo(20f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2.78f)
                curveToRelative(0f, -1.12f, -0.61f, -2.15f, -1.61f, -2.66f)
                close()
                moveTo(18f, 18f)
                horizontalLineTo(6f)
                verticalLineToRelative(-0.78f)
                curveToRelative(0f, -0.38f, 0.2f, -0.72f, 0.52f, -0.88f)
                curveTo(7.71f, 15.73f, 9.63f, 15f, 12f, 15f)
                curveToRelative(2.37f, 0f, 4.29f, 0.73f, 5.48f, 1.34f)
                curveToRelative(0.32f, 0.16f, 0.52f, 0.5f, 0.52f, 0.88f)
                verticalLineTo(18f)
                close()
                moveToRelative(-8.22f, -6f)
                horizontalLineToRelative(4.44f)
                curveToRelative(1.21f, 0f, 2.14f, -1.06f, 1.98f, -2.26f)
                lineToRelative(-0.32f, -2.45f)
                curveTo(15.57f, 5.39f, 13.92f, 4f, 12f, 4f)
                reflectiveCurveTo(8.43f, 5.39f, 8.12f, 7.29f)
                lineTo(7.8f, 9.74f)
                curveToRelative(-0.16f, 1.2f, 0.77f, 2.26f, 1.98f, 2.26f)
                close()
                moveToRelative(0.32f, -4.41f)
                curveTo(10.26f, 6.67f, 11.06f, 6f, 12f, 6f)
                reflectiveCurveToRelative(1.74f, 0.67f, 1.9f, 1.59f)
                lineToRelative(0.32f, 2.41f)
                horizontalLineTo(9.78f)
                lineToRelative(0.32f, -2.41f)
                close()
            }
        }.build()
        return _Person2!!
    }

@Suppress("ObjectPropertyName")
private var _Person2: ImageVector? = null
