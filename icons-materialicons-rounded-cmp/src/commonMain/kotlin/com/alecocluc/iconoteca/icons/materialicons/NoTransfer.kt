package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NoTransfer: ImageVector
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
                moveTo(20.49f, 21.9f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-1.01f, -1.01f)
                arcTo(1.504f, 1.504f, 0f, false, true, 16f, 19.5f)
                verticalLineTo(19f)
                horizontalLineTo(8f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                reflectiveCurveTo(5f, 20.33f, 5f, 19.5f)
                verticalLineToRelative(-1.28f)
                curveToRelative(-0.61f, -0.55f, -1f, -1.34f, -1f, -2.22f)
                verticalLineTo(6.83f)
                lineToRelative(-1.9f, -1.9f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(16.97f, 16.97f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.02f, 0.01f, 1.41f)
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
