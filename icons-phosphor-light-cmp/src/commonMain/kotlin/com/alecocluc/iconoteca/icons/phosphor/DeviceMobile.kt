package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DeviceMobile: ImageVector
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
                moveTo(176f, 18f)
                horizontalLineTo(80f)
                arcTo(22f, 22f, 0f, false, false, 58f, 40f)
                verticalLineTo(216f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineToRelative(96f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(40f)
                arcTo(22f, 22f, 0f, false, false, 176f, 18f)
                close()
                moveTo(70f, 62f)
                horizontalLineTo(186f)
                verticalLineTo(194f)
                horizontalLineTo(70f)
                close()
                moveTo(80f, 30f)
                horizontalLineToRelative(96f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineTo(50f)
                horizontalLineTo(70f)
                verticalLineTo(40f)
                arcTo(10f, 10f, 0f, false, true, 80f, 30f)
                close()
                moveToRelative(96f, 196f)
                horizontalLineTo(80f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(206f)
                horizontalLineTo(186f)
                verticalLineToRelative(10f)
                arcTo(10f, 10f, 0f, false, true, 176f, 226f)
                close()
            }
        }.build()
        return _DeviceMobile!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMobile: ImageVector? = null
