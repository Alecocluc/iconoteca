package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FirstPage: ImageVector
    get() {
        if (_FirstPage != null) {
            return _FirstPage!!
        }
        _FirstPage = ImageVector.Builder(
            name = "FirstPage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.7f, 15.89f)
                lineTo(13.82f, 12f)
                lineToRelative(3.89f, -3.89f)
                arcTo(0.996f, 0.996f, 0f, true, false, 16.3f, 6.7f)
                lineToRelative(-4.59f, 4.59f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(4.59f, 4.59f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                arcToRelative(0.993f, 0.993f, 0f, false, false, -0.01f, -1.4f)
                close()
                moveTo(7f, 6f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                close()
            }
        }.build()
        return _FirstPage!!
    }

@Suppress("ObjectPropertyName")
private var _FirstPage: ImageVector? = null
