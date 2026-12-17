package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DeviceMobileCamera: ImageVector
    get() {
        if (_DeviceMobileCamera != null) {
            return _DeviceMobileCamera!!
        }
        _DeviceMobileCamera = ImageVector.Builder(
            name = "DeviceMobileCamera",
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
                moveToRelative(10f, 198f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, 10f)
                horizontalLineTo(80f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(40f)
                arcTo(10f, 10f, 0f, false, true, 80f, 30f)
                horizontalLineToRelative(96f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                close()
                moveTo(138f, 60f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 60f)
                close()
            }
        }.build()
        return _DeviceMobileCamera!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceMobileCamera: ImageVector? = null
