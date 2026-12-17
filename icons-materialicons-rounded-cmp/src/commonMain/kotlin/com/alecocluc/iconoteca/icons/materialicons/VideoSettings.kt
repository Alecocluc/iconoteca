package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.VideoSettings: ImageVector
    get() {
        if (_VideoSettings != null) {
            return _VideoSettings!!
        }
        _VideoSettings = ImageVector.Builder(
            name = "VideoSettings",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6f)
                horizontalLineToRelative(16f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 12f)
                lineTo(9f, 8f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(7.71f, 6.43f)
                curveToRelative(0.03f, -0.29f, 0.04f, -0.58f, 0.01f, -0.86f)
                lineToRelative(1.07f, -0.85f)
                curveToRelative(0.1f, -0.08f, 0.12f, -0.21f, 0.06f, -0.32f)
                lineToRelative(-1.03f, -1.79f)
                curveToRelative(-0.06f, -0.11f, -0.19f, -0.15f, -0.31f, -0.11f)
                lineToRelative(-1.28f, 0.5f)
                arcToRelative(3.44f, 3.44f, 0f, false, false, -0.75f, -0.42f)
                lineToRelative(-0.2f, -1.36f)
                arcToRelative(0.249f, 0.249f, 0f, false, false, -0.25f, -0.22f)
                horizontalLineToRelative(-2.07f)
                curveToRelative(-0.12f, 0f, -0.23f, 0.09f, -0.25f, 0.21f)
                lineToRelative(-0.2f, 1.36f)
                curveToRelative(-0.26f, 0.11f, -0.51f, 0.26f, -0.74f, 0.42f)
                lineToRelative(-1.28f, -0.5f)
                curveToRelative(-0.12f, -0.05f, -0.25f, 0f, -0.31f, 0.11f)
                lineToRelative(-1.03f, 1.79f)
                curveToRelative(-0.06f, 0.11f, -0.04f, 0.24f, 0.06f, 0.32f)
                lineToRelative(1.07f, 0.86f)
                curveToRelative(-0.03f, 0.29f, -0.04f, 0.58f, -0.01f, 0.86f)
                lineToRelative(-1.07f, 0.85f)
                curveToRelative(-0.1f, 0.08f, -0.12f, 0.21f, -0.06f, 0.32f)
                lineToRelative(1.03f, 1.79f)
                curveToRelative(0.06f, 0.11f, 0.19f, 0.15f, 0.31f, 0.11f)
                lineToRelative(1.27f, -0.5f)
                curveToRelative(0.23f, 0.17f, 0.48f, 0.31f, 0.75f, 0.42f)
                lineToRelative(0.2f, 1.36f)
                curveToRelative(0.02f, 0.12f, 0.12f, 0.21f, 0.25f, 0.21f)
                horizontalLineToRelative(2.07f)
                curveToRelative(0.12f, 0f, 0.23f, -0.09f, 0.25f, -0.21f)
                lineToRelative(0.2f, -1.36f)
                curveToRelative(0.26f, -0.11f, 0.51f, -0.26f, 0.74f, -0.42f)
                lineToRelative(1.28f, 0.5f)
                curveToRelative(0.12f, 0.05f, 0.25f, 0f, 0.31f, -0.11f)
                lineToRelative(1.03f, -1.79f)
                curveToRelative(0.06f, -0.11f, 0.04f, -0.24f, -0.06f, -0.32f)
                lineToRelative(-1.06f, -0.85f)
                close()
                moveTo(19f, 19.5f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                close()
            }
        }.build()
        return _VideoSettings!!
    }

@Suppress("ObjectPropertyName")
private var _VideoSettings: ImageVector? = null
