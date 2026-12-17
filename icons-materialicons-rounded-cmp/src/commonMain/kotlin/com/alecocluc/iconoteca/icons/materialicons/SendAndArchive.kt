package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SendAndArchive: ImageVector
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
                moveTo(17f, 12f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                reflectiveCurveToRelative(-2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(2.15f, 5.85f)
                lineToRelative(-1.79f, 1.79f)
                curveToRelative(-0.2f, 0.2f, -0.51f, 0.2f, -0.71f, 0f)
                lineToRelative(-1.79f, -1.79f)
                curveToRelative(-0.32f, -0.31f, -0.1f, -0.85f, 0.35f, -0.85f)
                horizontalLineToRelative(1.29f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(1.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.36f, 0.85f)
                close()
            }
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
        }.build()
        return _SendAndArchive!!
    }

@Suppress("ObjectPropertyName")
private var _SendAndArchive: ImageVector? = null
