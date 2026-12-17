package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.AdfScanner: ImageVector
    get() {
        if (_AdfScanner != null) {
            return _AdfScanner!!
        }
        _AdfScanner = ImageVector.Builder(
            name = "AdfScanner",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                horizontalLineToRelative(-4f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                verticalLineToRelative(8f)
                horizontalLineTo(2f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(-8f)
                close()
                moveToRelative(-6f, 0f)
                horizontalLineTo(8f)
                verticalLineTo(6f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(2f, 5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _AdfScanner!!
    }

@Suppress("ObjectPropertyName")
private var _AdfScanner: ImageVector? = null
