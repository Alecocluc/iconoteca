package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DeviceMobile: ImageVector
    get() {
        if (_DeviceMobile != null) {
            return _DeviceMobile!!
        }
        _DeviceMobile = ImageVector.Builder(
            name = "DeviceMobile",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 12f)
                horizontalLineTo(80f)
                arcTo(28f, 28f, 0f, false, false, 52f, 40f)
                verticalLineTo(216f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(96f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(40f)
                arcTo(28f, 28f, 0f, false, false, 176f, 12f)
                close()
                moveTo(76f, 76f)
                horizontalLineTo(180f)
                verticalLineTo(180f)
                horizontalLineTo(76f)
                close()
                moveToRelative(4f, -40f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(52f)
                horizontalLineTo(76f)
                verticalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 80f, 36f)
                close()
                moveToRelative(96f, 184f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(204f)
                horizontalLineTo(180f)
                verticalLineToRelative(12f)
                arcTo(4f, 4f, 0f, false, true, 176f, 220f)
                close()
            }
        }.build()
        return _DeviceMobile!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMobile: ImageVector? = null
