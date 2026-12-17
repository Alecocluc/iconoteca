package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WifiMedium: ImageVector
    get() {
        if (_WifiMedium != null) {
            return _WifiMedium!!
        }
        _WifiMedium = ImageVector.Builder(
            name = "WifiMedium",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 204f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 144f, 204f)
                close()
                moveToRelative(63.45f, -84.36f)
                arcToRelative(128f, 128f, 0f, false, false, -158.9f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 14.9f, 18.81f)
                arcToRelative(104f, 104f, 0f, false, true, 129.1f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 14.9f, -18.81f)
                close()
                moveTo(175.07f, 155.3f)
                arcToRelative(80.05f, 80.05f, 0f, false, false, -94.14f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 14.14f, 19.4f)
                arcToRelative(56f, 56f, 0f, false, true, 65.86f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 14.14f, -19.4f)
                close()
            }
        }.build()
        return _WifiMedium!!
    }

@Suppress("ObjectPropertyName")
private var _WifiMedium: ImageVector? = null
