package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Repartition: ImageVector
    get() {
        if (_Repartition != null) {
            return _Repartition!!
        }
        _Repartition = ImageVector.Builder(
            name = "Repartition",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 21f)
                horizontalLineToRelative(15f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-15f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                close()
                moveToRelative(5.83f, -2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3.33f)
                close()
                moveTo(19f, 19f)
                horizontalLineToRelative(-3.33f)
                verticalLineToRelative(-2f)
                horizontalLineTo(19f)
                verticalLineToRelative(2f)
                close()
                moveTo(5f, 17f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(1.71f, -7.71f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0f, -1.42f)
                lineTo(5.83f, 7f)
                horizontalLineToRelative(11.06f)
                curveToRelative(1f, 0f, 1.92f, 0.68f, 2.08f, 1.66f)
                curveTo(19.18f, 9.91f, 18.21f, 11f, 17f, 11f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(12.82f)
                curveToRelative(2.09f, 0f, 3.96f, -1.52f, 4.16f, -3.6f)
                curveTo(21.21f, 7.02f, 19.34f, 5f, 17f, 5f)
                horizontalLineTo(5.83f)
                lineToRelative(0.88f, -0.88f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0f, -1.42f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(2.71f, 5.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineTo(5.3f, 9.29f)
                curveToRelative(0.38f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                close()
            }
        }.build()
        return _Repartition!!
    }

@Suppress("ObjectPropertyName")
private var _Repartition: ImageVector? = null
