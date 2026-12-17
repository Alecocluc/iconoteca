package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AddHomeWork: ImageVector
    get() {
        if (_AddHomeWork != null) {
            return _AddHomeWork!!
        }
        _AddHomeWork = ImageVector.Builder(
            name = "AddHomeWork",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 11.68f)
                verticalLineTo(11f)
                lineTo(8f, 6f)
                lineToRelative(-7f, 5f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.68f)
                curveToRelative(-0.43f, -0.91f, -0.68f, -1.92f, -0.68f, -3f)
                curveToRelative(0f, -2.79f, 1.64f, -5.19f, 4f, -6.32f)
                close()
                moveToRelative(8f, 1.43f)
                verticalLineTo(3f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.97f)
                lineToRelative(7f, 5f)
                verticalLineToRelative(1.11f)
                curveToRelative(0.33f, -0.05f, 0.66f, -0.08f, 1f, -0.08f)
                curveToRelative(1.96f, 0f, 3.73f, 0.81f, 5f, 2.11f)
                close()
                moveTo(17f, 7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 18f)
                curveToRelative(0f, -2.76f, -2.24f, -5f, -5f, -5f)
                reflectiveCurveToRelative(-5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                close()
                moveToRelative(-5.5f, 3f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(21f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(21f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _AddHomeWork!!
    }

@Suppress("ObjectPropertyName")
private var _AddHomeWork: ImageVector? = null
