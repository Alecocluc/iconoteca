package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.BreakfastDining: ImageVector
    get() {
        if (_BreakfastDining != null) {
            return _BreakfastDining!!
        }
        _BreakfastDining = ImageVector.Builder(
            name = "BreakfastDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(18f, 5f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                curveToRelative(0f, 0.71f, 0.38f, 1.35f, 1.01f, 1.73f)
                lineToRelative(0.99f, 0.58f)
                verticalLineTo(19f)
                horizontalLineToRelative(12f)
                verticalLineTo(9.3f)
                lineToRelative(1f, -0.58f)
                curveToRelative(0.63f, -0.36f, 1f, -1.01f, 1f, -1.72f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-2.29f, 8.7f)
                lineToRelative(-3f, 3f)
                curveToRelative(-0.2f, 0.2f, -0.45f, 0.3f, -0.71f, 0.3f)
                reflectiveCurveToRelative(-0.51f, -0.1f, -0.71f, -0.29f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 0f, -1.41f)
                lineToRelative(3f, -3f)
                curveToRelative(0.2f, -0.2f, 0.45f, -0.3f, 0.71f, -0.3f)
                reflectiveCurveToRelative(0.51f, 0.1f, 0.71f, 0.29f)
                lineToRelative(3f, 3f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 3f)
                horizontalLineTo(6f)
                curveTo(3.79f, 3f, 2f, 4.79f, 2f, 7f)
                curveToRelative(0f, 1.48f, 0.81f, 2.75f, 2f, 3.45f)
                verticalLineTo(19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-8.55f)
                curveToRelative(1.19f, -0.69f, 2f, -1.97f, 2f, -3.45f)
                curveToRelative(0f, -2.21f, -1.79f, -4f, -4f, -4f)
                close()
                moveToRelative(1f, 5.72f)
                lineToRelative(-1f, 0.58f)
                verticalLineTo(19f)
                horizontalLineTo(6f)
                verticalLineTo(9.31f)
                lineToRelative(-0.99f, -0.58f)
                curveTo(4.38f, 8.35f, 4f, 7.71f, 4f, 7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                curveToRelative(0f, 0.71f, -0.38f, 1.36f, -1f, 1.72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.71f, 9.29f)
                curveTo(12.51f, 9.1f, 12.26f, 9f, 12f, 9f)
                reflectiveCurveToRelative(-0.51f, 0.1f, -0.71f, 0.29f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(3f, 3f)
                curveToRelative(0.2f, 0.2f, 0.45f, 0.3f, 0.71f, 0.3f)
                reflectiveCurveToRelative(0.51f, -0.1f, 0.71f, -0.29f)
                lineToRelative(3f, -3f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-3f, -3.01f)
                close()
                moveTo(12f, 14.58f)
                lineTo(10.41f, 13f)
                lineTo(12f, 11.41f)
                lineTo(13.59f, 13f)
                lineTo(12f, 14.58f)
                close()
            }
        }.build()
        return _BreakfastDining!!
    }

@Suppress("ObjectPropertyName")
private var _BreakfastDining: ImageVector? = null
