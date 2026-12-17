package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Deck: ImageVector
    get() {
        if (_Deck != null) {
            return _Deck!!
        }
        _Deck = ImageVector.Builder(
            name = "Deck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.41f, 9f)
                curveToRelative(0.49f, 0f, 0.69f, -0.63f, 0.29f, -0.91f)
                lineTo(13.15f, 2.8f)
                arcToRelative(2f, 2f, 0f, false, false, -2.29f, 0f)
                lineTo(3.3f, 8.09f)
                curveToRelative(-0.4f, 0.28f, -0.2f, 0.91f, 0.29f, 0.91f)
                horizontalLineTo(11f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineTo(9f)
                horizontalLineToRelative(7.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 16f)
                horizontalLineTo(4.9f)
                lineToRelative(-0.57f, -3.02f)
                arcToRelative(1.003f, 1.003f, 0f, false, false, -1.97f, 0.37f)
                lineTo(3f, 16.74f)
                verticalLineTo(21f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(0.01f)
                curveToRelative(0.55f, 0f, 1f, -0.44f, 1f, -0.99f)
                lineTo(5.02f, 18f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(12.84f, -3.82f)
                curveToRelative(-0.54f, -0.1f, -1.06f, 0.26f, -1.17f, 0.8f)
                lineTo(19.1f, 16f)
                horizontalLineTo(16f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1.98f)
                lineToRelative(0.02f, 3.01f)
                curveToRelative(0f, 0.55f, 0.45f, 0.99f, 1f, 0.99f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-4.26f)
                lineToRelative(0.64f, -3.39f)
                curveToRelative(0.1f, -0.54f, -0.26f, -1.07f, -0.8f, -1.17f)
                close()
            }
        }.build()
        return _Deck!!
    }

@Suppress("ObjectPropertyName")
private var _Deck: ImageVector? = null
