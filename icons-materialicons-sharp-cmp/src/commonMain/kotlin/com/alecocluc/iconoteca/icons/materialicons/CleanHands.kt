package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.CleanHands: ImageVector
    get() {
        if (_CleanHands != null) {
            return _CleanHands!!
        }
        _CleanHands = ImageVector.Builder(
            name = "CleanHands",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.99f, 7f)
                lineToRelative(1.37f, -0.63f)
                lineToRelative(0.63f, -1.37f)
                lineToRelative(0.63f, 1.37f)
                lineToRelative(1.37f, 0.63f)
                lineToRelative(-1.37f, 0.63f)
                lineTo(16.99f, 9f)
                lineToRelative(-0.63f, -1.37f)
                lineTo(14.99f, 7f)
                close()
                moveTo(20f, 14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-2f, -4f, -2f, -4f)
                reflectiveCurveToRelative(-2f, 2.9f, -2f, 4f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveTo(1f, 22f)
                horizontalLineToRelative(4f)
                verticalLineTo(11f)
                horizontalLineTo(1f)
                verticalLineToRelative(11f)
                close()
                moveTo(9.24f, 9.5f)
                lineTo(15f, 11.65f)
                verticalLineTo(11f)
                arcToRelative(5f, 5f, 0f, false, false, -4f, -4.9f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                curveToRelative(0.57f, 0f, 1.1f, 0.17f, 1.55f, 0.45f)
                lineToRelative(1.43f, -1.43f)
                arcTo(4.899f, 4.899f, 0f, false, false, 13f, 2f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                verticalLineToRelative(2.11f)
                curveToRelative(-1.78f, 0.37f, -3.2f, 1.68f, -3.75f, 3.39f)
                horizontalLineToRelative(3.99f)
                close()
                moveTo(22f, 17f)
                horizontalLineToRelative(-9f)
                lineToRelative(-2.09f, -0.73f)
                lineToRelative(0.33f, -0.94f)
                lineTo(13f, 16f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                lineToRelative(-8.03f, -3f)
                horizontalLineTo(7f)
                verticalLineToRelative(9.02f)
                lineTo(14f, 22f)
                lineToRelative(8f, -3f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _CleanHands!!
    }

@Suppress("ObjectPropertyName")
private var _CleanHands: ImageVector? = null
