package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline.Cursor: ImageVector
    get() {
        if (_Cursor != null) {
            return _Cursor!!
        }
        _Cursor = ImageVector.Builder(
            name = "Cursor",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.082f, 2.182f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.103f, 0.557f)
                lineTo(8.528f, 15.467f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.917f, -0.007f)
                lineTo(5.57f, 10.694f)
                lineTo(0.803f, 8.652f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.006f, -0.916f)
                lineToRelative(12.728f, -5.657f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.556f, 0.103f)
                close()
                moveTo(2.25f, 8.184f)
                lineToRelative(3.897f, 1.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.262f, 0.263f)
                lineToRelative(1.67f, 3.897f)
                lineTo(12.743f, 3.52f)
                close()
            }
        }.build()
        return _Cursor!!
    }

@Suppress("ObjectPropertyName")
private var _Cursor: ImageVector? = null
