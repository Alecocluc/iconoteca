package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AllInclusive: ImageVector
    get() {
        if (_AllInclusive != null) {
            return _AllInclusive!!
        }
        _AllInclusive = ImageVector.Builder(
            name = "AllInclusive",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.6f, 6.62f)
                curveToRelative(-1.44f, 0f, -2.8f, 0.56f, -3.77f, 1.53f)
                lineTo(12f, 10.66f)
                lineTo(10.48f, 12f)
                horizontalLineToRelative(0.01f)
                lineTo(7.8f, 14.39f)
                curveToRelative(-0.64f, 0.64f, -1.49f, 0.99f, -2.4f, 0.99f)
                curveToRelative(-1.87f, 0f, -3.39f, -1.51f, -3.39f, -3.38f)
                reflectiveCurveTo(3.53f, 8.62f, 5.4f, 8.62f)
                curveToRelative(0.91f, 0f, 1.76f, 0.35f, 2.44f, 1.03f)
                lineToRelative(1.13f, 1f)
                lineToRelative(1.51f, -1.34f)
                lineTo(9.22f, 8.2f)
                arcTo(5.37f, 5.37f, 0f, false, false, 5.4f, 6.62f)
                curveTo(2.42f, 6.62f, 0f, 9.04f, 0f, 12f)
                reflectiveCurveToRelative(2.42f, 5.38f, 5.4f, 5.38f)
                curveToRelative(1.44f, 0f, 2.8f, -0.56f, 3.77f, -1.53f)
                lineToRelative(2.83f, -2.5f)
                lineToRelative(0.01f, 0.01f)
                lineTo(13.52f, 12f)
                horizontalLineToRelative(-0.01f)
                lineToRelative(2.69f, -2.39f)
                curveToRelative(0.64f, -0.64f, 1.49f, -0.99f, 2.4f, -0.99f)
                curveToRelative(1.87f, 0f, 3.39f, 1.51f, 3.39f, 3.38f)
                reflectiveCurveToRelative(-1.52f, 3.38f, -3.39f, 3.38f)
                curveToRelative(-0.9f, 0f, -1.76f, -0.35f, -2.44f, -1.03f)
                lineToRelative(-1.14f, -1.01f)
                lineToRelative(-1.51f, 1.34f)
                lineToRelative(1.27f, 1.12f)
                arcToRelative(5.386f, 5.386f, 0f, false, false, 3.82f, 1.57f)
                curveToRelative(2.98f, 0f, 5.4f, -2.41f, 5.4f, -5.38f)
                reflectiveCurveToRelative(-2.42f, -5.37f, -5.4f, -5.37f)
                close()
            }
        }.build()
        return _AllInclusive!!
    }

@Suppress("ObjectPropertyName")
private var _AllInclusive: ImageVector? = null
