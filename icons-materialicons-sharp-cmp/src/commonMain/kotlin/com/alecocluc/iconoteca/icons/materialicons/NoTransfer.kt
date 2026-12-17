package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.NoTransfer: ImageVector
    get() {
        if (_NoTransfer != null) {
            return _NoTransfer!!
        }
        _NoTransfer = ImageVector.Builder(
            name = "NoTransfer",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.78f, 2.95f)
                curveTo(7.24f, 2.16f, 9.48f, 2f, 12f, 2f)
                curveToRelative(4.42f, 0f, 8f, 0.5f, 8f, 4f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.35f, -0.08f, 0.67f, -0.19f, 0.98f)
                lineTo(13.83f, 11f)
                horizontalLineTo(18f)
                verticalLineTo(6f)
                horizontalLineTo(8.83f)
                lineTo(5.78f, 2.95f)
                close()
                moveToRelative(14f, 19.66f)
                lineTo(18.17f, 21f)
                horizontalLineTo(16f)
                verticalLineToRelative(-2f)
                horizontalLineTo(8f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2.78f)
                curveToRelative(-0.61f, -0.55f, -1f, -1.34f, -1f, -2.22f)
                verticalLineTo(6.83f)
                lineTo(1.39f, 4.22f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                lineToRelative(-1.4f, 1.42f)
                close()
                moveTo(9f, 15.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                reflectiveCurveTo(6f, 14.67f, 6f, 15.5f)
                reflectiveCurveTo(6.67f, 17f, 7.5f, 17f)
                reflectiveCurveTo(9f, 16.33f, 9f, 15.5f)
                close()
                moveTo(8.17f, 11f)
                lineTo(6f, 8.83f)
                verticalLineTo(11f)
                horizontalLineToRelative(2.17f)
                close()
            }
        }.build()
        return _NoTransfer!!
    }

@Suppress("ObjectPropertyName")
private var _NoTransfer: ImageVector? = null
