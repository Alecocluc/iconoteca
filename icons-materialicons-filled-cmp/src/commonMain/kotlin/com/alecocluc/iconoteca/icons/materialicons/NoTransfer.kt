package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.NoTransfer: ImageVector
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
                moveTo(21.19f, 21.19f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(4f, 6.83f)
                verticalLineTo(16f)
                curveToRelative(0f, 0.88f, 0.39f, 1.67f, 1f, 2.22f)
                verticalLineTo(20f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.05f, 0f, 0.09f, -0.02f, 0.14f, -0.03f)
                lineToRelative(1.64f, 1.64f)
                lineToRelative(1.41f, -1.42f)
                close()
                moveTo(7.5f, 17f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveTo(6.67f, 14f, 7.5f, 14f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(8.33f, 17f, 7.5f, 17f)
                close()
                moveTo(6f, 11f)
                verticalLineTo(8.83f)
                lineTo(8.17f, 11f)
                horizontalLineTo(6f)
                close()
                moveToRelative(2.83f, -5f)
                lineTo(5.78f, 2.95f)
                curveTo(7.24f, 2.16f, 9.48f, 2f, 12f, 2f)
                curveToRelative(4.42f, 0f, 8f, 0.5f, 8f, 4f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.35f, -0.08f, 0.67f, -0.19f, 0.98f)
                lineTo(13.83f, 11f)
                horizontalLineTo(18f)
                verticalLineTo(6f)
                horizontalLineTo(8.83f)
                close()
            }
        }.build()
        return _NoTransfer!!
    }

@Suppress("ObjectPropertyName")
private var _NoTransfer: ImageVector? = null
