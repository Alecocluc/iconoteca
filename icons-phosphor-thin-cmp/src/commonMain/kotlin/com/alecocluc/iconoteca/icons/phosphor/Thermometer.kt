package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Thermometer: ImageVector
    get() {
        if (_Thermometer != null) {
            return _Thermometer!!
        }
        _Thermometer = ImageVector.Builder(
            name = "Thermometer",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 60f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 212f, 60f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 212f, 100f)
                close()
                moveToRelative(-88f, 56.29f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(68.29f)
                arcToRelative(28f, 28f, 0f, true, false, 8f, 0f)
                close()
                moveTo(120f, 204f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 120f, 204f)
                close()
                moveToRelative(36f, -68f)
                verticalLineTo(48f)
                arcToRelative(36f, 36f, 0f, false, false, -72f, 0f)
                verticalLineToRelative(88f)
                arcToRelative(60f, 60f, 0f, true, false, 72f, 0f)
                close()
                moveTo(120f, 236f)
                arcToRelative(52f, 52f, 0f, false, true, -29.71f, -94.68f)
                arcTo(4f, 4f, 0f, false, false, 92f, 138f)
                verticalLineTo(48f)
                arcToRelative(28f, 28f, 0f, false, true, 56f, 0f)
                verticalLineToRelative(90f)
                arcToRelative(4f, 4f, 0f, false, false, 1.71f, 3.28f)
                arcTo(52f, 52f, 0f, false, true, 120f, 236f)
                close()
            }
        }.build()
        return _Thermometer!!
    }

@Suppress("ObjectPropertyName")
private var _Thermometer: ImageVector? = null
