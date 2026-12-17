package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberSquareZero: ImageVector
    get() {
        if (_NumberSquareZero != null) {
            return _NumberSquareZero!!
        }
        _NumberSquareZero = ImageVector.Builder(
            name = "NumberSquareZero",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 74f)
                curveToRelative(-13.52f, 0f, -24.69f, 6.12f, -32.29f, 17.71f)
                curveTo(89.45f, 101.24f, 86f, 114.13f, 86f, 128f)
                reflectiveCurveToRelative(3.45f, 26.76f, 9.7f, 36.29f)
                curveTo(103.31f, 175.88f, 114.47f, 182f, 128f, 182f)
                reflectiveCurveToRelative(24.69f, -6.12f, 32.29f, -17.71f)
                curveToRelative(6.26f, -9.53f, 9.71f, -22.42f, 9.71f, -36.29f)
                reflectiveCurveToRelative(-3.45f, -26.76f, -9.7f, -36.29f)
                curveTo(152.69f, 80.12f, 141.52f, 74f, 128f, 74f)
                close()
                moveToRelative(0f, 96f)
                curveToRelative(-20.72f, 0f, -30f, -21.09f, -30f, -42f)
                reflectiveCurveToRelative(9.28f, -42f, 30f, -42f)
                reflectiveCurveToRelative(30f, 21.09f, 30f, 42f)
                reflectiveCurveTo(148.72f, 170f, 128f, 170f)
                close()
                moveTo(208f, 34f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
                moveToRelative(2f, 174f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _NumberSquareZero!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareZero: ImageVector? = null
