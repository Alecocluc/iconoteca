package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CircleHalfTilt: ImageVector
    get() {
        if (_CircleHalfTilt != null) {
            return _CircleHalfTilt!!
        }
        _CircleHalfTilt = ImageVector.Builder(
            name = "CircleHalfTilt",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204.37f, 51.6f)
                arcTo(108.08f, 108.08f, 0f, true, false, 236f, 128f)
                arcTo(108.09f, 108.09f, 0f, false, false, 204.37f, 51.6f)
                close()
                moveTo(176f, 197f)
                arcToRelative(83.43f, 83.43f, 0f, false, true, -16f, 8.75f)
                verticalLineTo(113f)
                lineToRelative(16f, -16f)
                close()
                moveTo(68.6f, 68.58f)
                arcTo(84.08f, 84.08f, 0f, false, true, 178.3f, 60.7f)
                lineTo(60.72f, 178.33f)
                arcTo(84.08f, 84.08f, 0f, false, true, 68.6f, 68.58f)
                close()
                moveTo(96f, 177f)
                verticalLineToRelative(28.69f)
                arcTo(83.63f, 83.63f, 0f, false, true, 77.7f, 195.3f)
                close()
                moveToRelative(24f, 34.62f)
                verticalLineTo(153f)
                lineToRelative(16f, -16f)
                verticalLineToRelative(74.64f)
                arcTo(84.68f, 84.68f, 0f, false, true, 120f, 211.62f)
                close()
                moveToRelative(80f, -40.27f)
                verticalLineTo(84.65f)
                arcToRelative(84.24f, 84.24f, 0f, false, true, 0f, 86.7f)
                close()
            }
        }.build()
        return _CircleHalfTilt!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHalfTilt: ImageVector? = null
