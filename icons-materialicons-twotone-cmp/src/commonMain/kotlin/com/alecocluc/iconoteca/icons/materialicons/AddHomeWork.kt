package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AddHomeWork: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 5f)
                verticalLineToRelative(1.4f)
                lineToRelative(5f, 3.57f)
                verticalLineToRelative(1.11f)
                curveToRelative(0.33f, -0.05f, 0.66f, -0.08f, 1f, -0.08f)
                curveToRelative(1.08f, 0f, 2.09f, 0.25f, 3f, 0.68f)
                verticalLineTo(5f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(7f, 4f)
                horizontalLineToRelative(-2f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(6.68f)
                curveToRelative(0.75f, 0.36f, 1.43f, 0.84f, 2f, 1.42f)
                verticalLineTo(3f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.97f)
                lineToRelative(2f, 1.43f)
                verticalLineTo(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(8f, 6f)
                lineToRelative(-7f, 5f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2.68f)
                curveToRelative(-0.43f, -0.91f, -0.68f, -1.92f, -0.68f, -3f)
                verticalLineToRelative(-4f)
                horizontalLineTo(5f)
                verticalLineToRelative(5f)
                horizontalLineTo(3f)
                verticalLineToRelative(-6.97f)
                lineToRelative(5f, -3.57f)
                lineToRelative(5f, 3.57f)
                verticalLineToRelative(1.08f)
                curveToRelative(0.57f, -0.59f, 1.25f, -1.07f, 2f, -1.42f)
                verticalLineTo(11f)
                lineTo(8f, 6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(8f, 8.46f)
                lineToRelative(-5f, 3.57f)
                verticalLineTo(19f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(4f)
                curveToRelative(0f, -1.91f, 0.76f, -3.63f, 2f, -4.89f)
                verticalLineToRelative(-1.08f)
                lineTo(8f, 8.46f)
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
                moveToRelative(3f, 5.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineTo(21f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(21f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _AddHomeWork!!
    }

@Suppress("ObjectPropertyName")
private var _AddHomeWork: ImageVector? = null
