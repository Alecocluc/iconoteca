package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.VideoSettings: ImageVector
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
                moveTo(3f, 6f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2f)
                verticalLineTo(4f)
                horizontalLineTo(1f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(-2f)
                horizontalLineTo(3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 12f)
                lineTo(9f, 8f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(7.72f, 5.57f)
                lineToRelative(1.23f, -0.98f)
                lineToRelative(-1.25f, -2.17f)
                lineToRelative(-1.47f, 0.58f)
                arcToRelative(3.44f, 3.44f, 0f, false, false, -0.75f, -0.42f)
                lineTo(20.25f, 13f)
                horizontalLineToRelative(-2.5f)
                lineToRelative(-0.24f, 1.58f)
                curveToRelative(-0.26f, 0.11f, -0.51f, 0.26f, -0.74f, 0.42f)
                lineToRelative(-1.48f, -0.58f)
                lineToRelative(-1.25f, 2.17f)
                lineToRelative(1.24f, 0.99f)
                curveToRelative(-0.03f, 0.29f, -0.04f, 0.58f, -0.01f, 0.86f)
                lineToRelative(-1.23f, 0.98f)
                lineToRelative(1.25f, 2.17f)
                lineToRelative(1.48f, -0.59f)
                curveToRelative(0.23f, 0.17f, 0.48f, 0.31f, 0.75f, 0.42f)
                lineToRelative(0.23f, 1.58f)
                horizontalLineToRelative(2.5f)
                lineToRelative(0.24f, -1.58f)
                curveToRelative(0.26f, -0.11f, 0.51f, -0.26f, 0.74f, -0.42f)
                lineToRelative(1.48f, 0.58f)
                lineToRelative(1.25f, -2.17f)
                lineToRelative(-1.24f, -0.99f)
                curveToRelative(0.03f, -0.28f, 0.03f, -0.57f, 0f, -0.85f)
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
