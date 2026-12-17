package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.RMobiledata: ImageVector
    get() {
        if (_RMobiledata != null) {
            return _RMobiledata!!
        }
        _RMobiledata = ImageVector.Builder(
            name = "RMobiledata",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.8f, 7.2f)
                lineToRelative(0.65f, 1.52f)
                arcTo(0.915f, 0.915f, 0f, false, true, 7.61f, 10f)
                curveToRelative(-0.37f, 0f, -0.7f, -0.22f, -0.85f, -0.56f)
                lineToRelative(-0.89f, -2.11f)
                horizontalLineTo(4f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 0.51f, -0.41f, 0.92f, -0.92f, 0.92f)
                horizontalLineToRelative(-0.16f)
                curveTo(2.41f, 10f, 2f, 9.59f, 2f, 9.08f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(4f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(1.33f)
                curveToRelative(0f, 0.8f, -0.53f, 1.54f, -1.2f, 1.87f)
                close()
                moveTo(7f, 4f)
                horizontalLineTo(4f)
                verticalLineToRelative(1.33f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _RMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _RMobiledata: ImageVector? = null
