package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.CircleHalfTilt: ImageVector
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
                moveTo(201.54f, 54.46f)
                arcTo(104f, 104f, 0f, false, false, 54.46f, 201.54f)
                arcTo(104f, 104f, 0f, false, false, 201.54f, 54.46f)
                close()
                moveTo(184f, 195.87f)
                arcToRelative(87.16f, 87.16f, 0f, false, true, -16f, 10.5f)
                verticalLineTo(99.31f)
                lineToRelative(16f, -16f)
                close()
                moveToRelative(-80f, -32.56f)
                lineToRelative(16f, -16f)
                verticalLineToRelative(68.28f)
                arcToRelative(88.37f, 88.37f, 0f, false, true, -16f, -3f)
                close()
                moveTo(88f, 206.37f)
                arcToRelative(87f, 87f, 0f, false, true, -16.3f, -10.76f)
                lineTo(88f, 179.31f)
                close()
                moveToRelative(48f, -75.06f)
                lineToRelative(16f, -16f)
                verticalLineToRelative(97.32f)
                arcToRelative(88.37f, 88.37f, 0f, false, true, -16f, 3f)
                close()
                moveTo(40f, 128f)
                arcTo(88f, 88f, 0f, false, true, 184.3f, 60.39f)
                lineTo(60.38f, 184.31f)
                arcTo(87.34f, 87.34f, 0f, false, true, 40f, 128f)
                close()
                moveToRelative(160f, 50.59f)
                verticalLineTo(77.41f)
                arcToRelative(88f, 88f, 0f, false, true, 0f, 101.18f)
                close()
            }
        }.build()
        return _CircleHalfTilt!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHalfTilt: ImageVector? = null
