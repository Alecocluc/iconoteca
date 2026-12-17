package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.TypeSpecimen: ImageVector
    get() {
        if (_TypeSpecimen != null) {
            return _TypeSpecimen!!
        }
        _TypeSpecimen = ImageVector.Builder(
            name = "TypeSpecimen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(14.04f, 7.17f)
                horizontalLineToRelative(-0.08f)
                lineToRelative(-1.31f, 3.72f)
                horizontalLineToRelative(2.69f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8f, 16f)
                horizontalLineToRelative(12f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(5.2f, -10.5f)
                horizontalLineToRelative(1.61f)
                lineToRelative(3.38f, 9f)
                horizontalLineToRelative(-1.56f)
                lineToRelative(-0.8f, -2.3f)
                horizontalLineTo(12.2f)
                lineToRelative(-0.82f, 2.3f)
                horizontalLineTo(9.81f)
                lineToRelative(3.39f, -9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6f)
                horizontalLineTo(2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2f)
                horizontalLineTo(8f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 14f)
                horizontalLineTo(8f)
                verticalLineTo(4f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.19f, 12.2f)
                horizontalLineToRelative(3.63f)
                lineToRelative(0.8f, 2.3f)
                horizontalLineToRelative(1.56f)
                lineToRelative(-3.38f, -9f)
                horizontalLineToRelative(-1.6f)
                lineToRelative(-3.38f, 9f)
                horizontalLineToRelative(1.56f)
                lineToRelative(0.81f, -2.3f)
                close()
                moveToRelative(1.77f, -5.03f)
                horizontalLineToRelative(0.08f)
                lineToRelative(1.31f, 3.72f)
                horizontalLineToRelative(-2.69f)
                lineToRelative(1.3f, -3.72f)
                close()
            }
        }.build()
        return _TypeSpecimen!!
    }

@Suppress("ObjectPropertyName")
private var _TypeSpecimen: ImageVector? = null
