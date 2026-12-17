package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SendAndArchive: ImageVector
    get() {
        if (_SendAndArchive != null) {
            return _SendAndArchive!!
        }
        _SendAndArchive = ImageVector.Builder(
            name = "SendAndArchive",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 10f)
                curveToRelative(0.1f, 0f, 0.19f, 0.01f, 0.28f, 0.01f)
                lineTo(3f, 4f)
                verticalLineToRelative(6f)
                lineToRelative(8f, 2f)
                lineToRelative(-8f, 2f)
                verticalLineToRelative(6f)
                lineToRelative(7f, -2.95f)
                verticalLineTo(17f)
                curveToRelative(0f, -3.87f, 3.13f, -7f, 7f, -7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 12f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                reflectiveCurveToRelative(-2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(0f, 8f)
                lineToRelative(-3f, -3f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(3f)
                horizontalLineTo(20f)
                lineToRelative(-3f, 3f)
                close()
            }
        }.build()
        return _SendAndArchive!!
    }

@Suppress("ObjectPropertyName")
private var _SendAndArchive: ImageVector? = null
