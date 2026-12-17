package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AddHomeWork: ImageVector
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
                moveTo(14.96f, 11.7f)
                arcToRelative(1.98f, 1.98f, 0f, false, false, -0.8f, -1.3f)
                lineToRelative(-5f, -3.57f)
                curveToRelative(-0.7f, -0.5f, -1.63f, -0.5f, -2.32f, 0f)
                lineToRelative(-5f, 3.57f)
                curveToRelative(-0.53f, 0.38f, -0.84f, 0.98f, -0.84f, 1.63f)
                verticalLineTo(19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.68f)
                curveToRelative(-0.43f, -0.91f, -0.68f, -1.92f, -0.68f, -3f)
                arcToRelative(6.99f, 6.99f, 0f, false, true, 3.96f, -6.3f)
                close()
                moveTo(23f, 13.11f)
                verticalLineTo(4.97f)
                curveTo(23f, 3.88f, 22.12f, 3f, 21.03f, 3f)
                horizontalLineToRelative(-9.06f)
                curveTo(10.88f, 3f, 10f, 3.88f, 10f, 4.97f)
                lineToRelative(0.02f, 0.05f)
                curveToRelative(0.1f, 0.06f, 0.21f, 0.11f, 0.3f, 0.18f)
                lineToRelative(5f, 3.57f)
                curveToRelative(0.79f, 0.56f, 1.34f, 1.4f, 1.56f, 2.32f)
                curveToRelative(0.37f, -0.05f, 0.74f, -0.09f, 1.12f, -0.09f)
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
