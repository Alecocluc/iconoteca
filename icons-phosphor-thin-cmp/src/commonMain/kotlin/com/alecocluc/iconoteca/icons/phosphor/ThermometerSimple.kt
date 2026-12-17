package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ThermometerSimple: ImageVector
    get() {
        if (_ThermometerSimple != null) {
            return _ThermometerSimple!!
        }
        _ThermometerSimple = ImageVector.Builder(
            name = "ThermometerSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(132f, 156.29f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(68.29f)
                arcToRelative(28f, 28f, 0f, true, false, 8f, 0f)
                close()
                moveTo(128f, 204f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 204f)
                close()
                moveToRelative(36f, -68f)
                verticalLineTo(48f)
                arcToRelative(36f, 36f, 0f, false, false, -72f, 0f)
                verticalLineToRelative(88f)
                arcToRelative(60f, 60f, 0f, true, false, 72f, 0f)
                close()
                moveTo(128f, 236f)
                arcToRelative(52f, 52f, 0f, false, true, -29.71f, -94.68f)
                arcTo(4f, 4f, 0f, false, false, 100f, 138f)
                verticalLineTo(48f)
                arcToRelative(28f, 28f, 0f, false, true, 56f, 0f)
                verticalLineToRelative(90f)
                arcToRelative(4f, 4f, 0f, false, false, 1.71f, 3.28f)
                arcTo(52f, 52f, 0f, false, true, 128f, 236f)
                close()
            }
        }.build()
        return _ThermometerSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ThermometerSimple: ImageVector? = null
