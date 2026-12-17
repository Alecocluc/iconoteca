package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.TextIncrease: ImageVector
    get() {
        if (_TextIncrease != null) {
            return _TextIncrease!!
        }
        _TextIncrease = ImageVector.Builder(
            name = "TextIncrease",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.61f, 19f)
                curveToRelative(0.48f, 0f, 0.91f, -0.3f, 1.06f, -0.75f)
                lineToRelative(1.01f, -2.83f)
                horizontalLineToRelative(5.65f)
                lineToRelative(0.99f, 2.82f)
                curveToRelative(0.16f, 0.46f, 0.59f, 0.76f, 1.07f, 0.76f)
                curveToRelative(0.79f, 0f, 1.33f, -0.79f, 1.05f, -1.52f)
                lineTo(9.19f, 6.17f)
                curveTo(8.93f, 5.47f, 8.25f, 5f, 7.5f, 5f)
                reflectiveCurveToRelative(-1.43f, 0.47f, -1.69f, 1.17f)
                lineTo(1.56f, 17.48f)
                curveToRelative(-0.28f, 0.73f, 0.27f, 1.52f, 1.05f, 1.52f)
                close()
                moveTo(7.44f, 7.6f)
                horizontalLineToRelative(0.12f)
                lineToRelative(2.03f, 5.79f)
                horizontalLineTo(5.41f)
                lineTo(7.44f, 7.6f)
                close()
                moveTo(15f, 12f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                close()
            }
        }.build()
        return _TextIncrease!!
    }

@Suppress("ObjectPropertyName")
private var _TextIncrease: ImageVector? = null
