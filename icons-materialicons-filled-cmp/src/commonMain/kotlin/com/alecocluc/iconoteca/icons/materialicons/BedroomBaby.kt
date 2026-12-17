package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.BedroomBaby: ImageVector
    get() {
        if (_BedroomBaby != null) {
            return _BedroomBaby!!
        }
        _BedroomBaby = ImageVector.Builder(
            name = "BedroomBaby",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-8f, 16f)
                curveToRelative(-2.64f, 0f, -5.13f, -1.03f, -7f, -2.9f)
                lineToRelative(1.06f, -1.06f)
                curveToRelative(0.34f, 0.34f, 0.71f, 0.65f, 1.1f, 0.92f)
                lineTo(8f, 13.5f)
                verticalLineTo(9.51f)
                lineToRelative(-1.55f, 0.99f)
                lineToRelative(-0.95f, -1f)
                lineTo(7f, 7.76f)
                lineTo(6f, 7f)
                horizontalLineToRelative(3.65f)
                lineToRelative(1.73f, 3f)
                horizontalLineTo(17f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(2.5f)
                lineToRelative(0.84f, 1.46f)
                curveToRelative(0.39f, -0.28f, 0.76f, -0.58f, 1.1f, -0.92f)
                lineTo(19f, 15.1f)
                arcToRelative(9.842f, 9.842f, 0f, false, true, -7f, 2.9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.69f, 14.24f)
                arcToRelative(7.72f, 7.72f, 0f, false, true, -5.4f, 0f)
                lineToRelative(-0.81f, 1.41f)
                lineToRelative(-0.03f, 0.06f)
                curveToRelative(1.1f, 0.52f, 2.28f, 0.79f, 3.53f, 0.79f)
                reflectiveCurveToRelative(2.45f, -0.28f, 3.55f, -0.79f)
                lineToRelative(-0.03f, -0.06f)
                lineToRelative(-0.81f, -1.41f)
                close()
            }
        }.build()
        return _BedroomBaby!!
    }

@Suppress("ObjectPropertyName")
private var _BedroomBaby: ImageVector? = null
