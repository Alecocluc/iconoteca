package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TextRotationNone: ImageVector
    get() {
        if (_TextRotationNone != null) {
            return _TextRotationNone!!
        }
        _TextRotationNone = ImageVector.Builder(
            name = "TextRotationNone",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.65f, 17.65f)
                lineToRelative(-1.79f, -1.79f)
                arcToRelative(0.501f, 0.501f, 0f, false, false, -0.86f, 0.35f)
                verticalLineTo(17f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(0.79f)
                curveToRelative(0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f)
                lineToRelative(1.79f, -1.79f)
                curveToRelative(0.2f, -0.19f, 0.2f, -0.51f, 0.01f, -0.7f)
                close()
                moveTo(9.5f, 11.8f)
                horizontalLineToRelative(5f)
                lineToRelative(0.66f, 1.6f)
                curveToRelative(0.15f, 0.36f, 0.5f, 0.6f, 0.89f, 0.6f)
                curveToRelative(0.69f, 0f, 1.15f, -0.71f, 0.88f, -1.34f)
                lineToRelative(-3.88f, -8.97f)
                curveTo(12.87f, 3.27f, 12.46f, 3f, 12f, 3f)
                curveToRelative(-0.46f, 0f, -0.87f, 0.27f, -1.05f, 0.69f)
                lineToRelative(-3.88f, 8.97f)
                curveToRelative(-0.27f, 0.63f, 0.2f, 1.34f, 0.89f, 1.34f)
                curveToRelative(0.39f, 0f, 0.74f, -0.24f, 0.89f, -0.6f)
                lineToRelative(0.65f, -1.6f)
                close()
                moveTo(12f, 4.98f)
                lineTo(13.87f, 10f)
                horizontalLineToRelative(-3.74f)
                lineTo(12f, 4.98f)
                close()
            }
        }.build()
        return _TextRotationNone!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotationNone: ImageVector? = null
