package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.OrangeSlice: ImageVector
    get() {
        if (_OrangeSlice != null) {
            return _OrangeSlice!!
        }
        _OrangeSlice = ImageVector.Builder(
            name = "OrangeSlice",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 76f)
                horizontalLineTo(12f)
                arcTo(12f, 12f, 0f, false, false, 0f, 88f)
                verticalLineToRelative(4f)
                arcToRelative(128f, 128f, 0f, false, false, 256f, 0f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 244f, 76f)
                close()
                moveTo(64.52f, 100f)
                horizontalLineToRelative(42.69f)
                lineTo(84.67f, 139.05f)
                arcTo(63.87f, 63.87f, 0f, false, true, 64.52f, 100f)
                close()
                moveTo(128f, 112f)
                lineToRelative(22.94f, 39.73f)
                arcToRelative(63.76f, 63.76f, 0f, false, true, -45.88f, 0f)
                close()
                moveToRelative(43.33f, 27.05f)
                lineTo(148.79f, 100f)
                horizontalLineToRelative(42.69f)
                arcTo(63.87f, 63.87f, 0f, false, true, 171.33f, 139.05f)
                close()
                moveTo(128f, 196f)
                arcTo(104.15f, 104.15f, 0f, false, true, 24.3f, 100f)
                horizontalLineTo(40.37f)
                arcToRelative(88f, 88f, 0f, false, false, 175.26f, 0f)
                horizontalLineTo(231.7f)
                arcTo(104.15f, 104.15f, 0f, false, true, 128f, 196f)
                close()
            }
        }.build()
        return _OrangeSlice!!
    }

@Suppress("ObjectPropertyName")
private var _OrangeSlice: ImageVector? = null
