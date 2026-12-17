package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.NoLuggage: ImageVector
    get() {
        if (_NoLuggage != null) {
            return _NoLuggage!!
        }
        _NoLuggage = ImageVector.Builder(
            name = "NoLuggage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.75f, 9f)
                verticalLineToRelative(0.92f)
                lineToRelative(1.75f, 1.75f)
                verticalLineTo(9f)
                horizontalLineTo(16f)
                verticalLineToRelative(4.17f)
                lineToRelative(3f, 3f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-0.17f)
                lineToRelative(3f, 3f)
                horizontalLineToRelative(0.92f)
                close()
                moveTo(10.5f, 3.5f)
                horizontalLineToRelative(3f)
                verticalLineTo(6f)
                horizontalLineToRelative(-3f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(10.69f, 17.69f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineToRelative(3.63f, 3.63f)
                curveToRelative(0f, 0.05f, -0.02f, 0.1f, -0.02f, 0.15f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                horizontalLineToRelative(6f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                curveToRelative(0.34f, 0f, 0.65f, -0.09f, 0.93f, -0.24f)
                lineToRelative(1.85f, 1.85f)
                lineToRelative(1.41f, -1.42f)
                close()
                moveTo(8f, 18f)
                verticalLineToRelative(-7.17f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(18f)
                horizontalLineTo(8f)
                close()
                moveToRelative(4.75f, 0f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-3.92f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(18f)
                close()
            }
        }.build()
        return _NoLuggage!!
    }

@Suppress("ObjectPropertyName")
private var _NoLuggage: ImageVector? = null
