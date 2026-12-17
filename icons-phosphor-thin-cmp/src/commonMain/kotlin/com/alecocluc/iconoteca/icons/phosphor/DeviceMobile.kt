package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.DeviceMobile: ImageVector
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
                moveTo(176f, 20f)
                horizontalLineTo(80f)
                arcTo(20f, 20f, 0f, false, false, 60f, 40f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(96f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 176f, 20f)
                close()
                moveTo(68f, 60f)
                horizontalLineTo(188f)
                verticalLineTo(196f)
                horizontalLineTo(68f)
                close()
                moveTo(80f, 28f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(52f)
                horizontalLineTo(68f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 80f, 28f)
                close()
                moveToRelative(96f, 200f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(204f)
                horizontalLineTo(188f)
                verticalLineToRelative(12f)
                arcTo(12f, 12f, 0f, false, true, 176f, 228f)
                close()
            }
        }.build()
        return _DeviceMobile!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMobile: ImageVector? = null
