package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CarProfile: ImageVector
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
                moveTo(236f, 108f)
                horizontalLineTo(213f)
                lineTo(170.83f, 65.86f)
                arcTo(19.86f, 19.86f, 0f, false, false, 156.69f, 60f)
                horizontalLineTo(48.28f)
                arcToRelative(20f, 20f, 0f, false, false, -16.64f, 8.91f)
                lineTo(2f, 113.34f)
                arcTo(12f, 12f, 0f, false, false, 0f, 120f)
                verticalLineToRelative(48f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(33.5f)
                arcToRelative(34f, 34f, 0f, false, false, 65f, 0f)
                horizontalLineToRelative(59f)
                arcToRelative(34f, 34f, 0f, false, false, 65f, 0f)
                horizontalLineTo(236f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(128f)
                arcTo(20f, 20f, 0f, false, false, 236f, 108f)
                close()
                moveTo(50.42f, 84f)
                horizontalLineTo(155f)
                lineToRelative(24f, 24f)
                horizontalLineTo(34.42f)
                close()
                moveTo(66f, 188f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 66f, 188f)
                close()
                moveToRelative(124f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 190f, 188f)
                close()
                moveToRelative(42f, -24f)
                horizontalLineTo(221f)
                arcTo(34f, 34f, 0f, false, false, 159f, 164f)
                horizontalLineTo(97f)
                arcTo(34f, 34f, 0f, false, false, 35f, 164f)
                horizontalLineTo(24f)
                verticalLineTo(132f)
                horizontalLineTo(232f)
                close()
            }
        }.build()
        return _CarProfile!!
    }

@Suppress("ObjectPropertyName")
private var _CarProfile: ImageVector? = null
