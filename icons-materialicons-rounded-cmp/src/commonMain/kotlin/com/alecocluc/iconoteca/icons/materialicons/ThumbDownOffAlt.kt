package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ThumbDownOffAlt: ImageVector
    get() {
        if (_ThumbDownOffAlt != null) {
            return _ThumbDownOffAlt!!
        }
        _ThumbDownOffAlt = ImageVector.Builder(
            name = "ThumbDownOffAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.99f, 3f)
                horizontalLineTo(6f)
                curveToRelative(-0.8f, 0f, -1.52f, 0.48f, -1.83f, 1.21f)
                lineTo(0.91f, 11.82f)
                curveTo(0.06f, 13.8f, 1.51f, 16f, 3.66f, 16f)
                horizontalLineToRelative(5.65f)
                lineToRelative(-0.95f, 4.58f)
                curveToRelative(-0.1f, 0.5f, 0.05f, 1.01f, 0.41f, 1.37f)
                curveToRelative(0.29f, 0.29f, 0.67f, 0.43f, 1.05f, 0.43f)
                reflectiveCurveToRelative(0.77f, -0.15f, 1.06f, -0.44f)
                lineToRelative(5.53f, -5.54f)
                curveToRelative(0.37f, -0.37f, 0.58f, -0.88f, 0.58f, -1.41f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-4.33f, 16.33f)
                lineToRelative(0.61f, -2.92f)
                lineToRelative(0.5f, -2.41f)
                horizontalLineTo(3.66f)
                curveToRelative(-0.47f, 0f, -0.72f, -0.28f, -0.83f, -0.45f)
                arcToRelative(0.972f, 0.972f, 0f, false, true, -0.08f, -0.95f)
                lineTo(6f, 5f)
                horizontalLineToRelative(8.99f)
                verticalLineToRelative(9.99f)
                lineToRelative(-4.33f, 4.34f)
                close()
                moveTo(21f, 3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
            }
        }.build()
        return _ThumbDownOffAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbDownOffAlt: ImageVector? = null
