package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CarProfile: ImageVector
    get() {
        if (_CarProfile != null) {
            return _CarProfile!!
        }
        _CarProfile = ImageVector.Builder(
            name = "CarProfile",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 116f)
                horizontalLineTo(209.66f)
                lineTo(165.17f, 71.52f)
                arcTo(11.9f, 11.9f, 0f, false, false, 156.69f, 68f)
                horizontalLineTo(44.28f)
                arcToRelative(12f, 12f, 0f, false, false, -10f, 5.34f)
                lineTo(4.67f, 117.78f)
                arcTo(4f, 4f, 0f, false, false, 4f, 120f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(36.29f)
                arcToRelative(28f, 28f, 0f, false, false, 55.42f, 0f)
                horizontalLineToRelative(72.58f)
                arcToRelative(28f, 28f, 0f, false, false, 55.42f, 0f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(128f)
                arcTo(12f, 12f, 0f, false, false, 240f, 116f)
                close()
                moveTo(41f, 77.78f)
                arcTo(4f, 4f, 0f, false, true, 44.28f, 76f)
                horizontalLineTo(156.69f)
                arcToRelative(4f, 4f, 0f, false, true, 2.82f, 1.17f)
                lineTo(198.34f, 116f)
                horizontalLineTo(15.47f)
                close()
                moveTo(64f, 196f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 64f, 196f)
                close()
                moveToRelative(128f, 0f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 192f, 196f)
                close()
                moveToRelative(52f, -28f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(219.71f)
                arcToRelative(28f, 28f, 0f, false, false, -55.42f, 0f)
                horizontalLineTo(91.71f)
                arcToRelative(28f, 28f, 0f, false, false, -55.42f, 0f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(124f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _CarProfile!!
    }

@Suppress("ObjectPropertyName")
private var _CarProfile: ImageVector? = null
