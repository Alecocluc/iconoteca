package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Code: ImageVector
    get() {
        if (_Code != null) {
            return _Code!!
        }
        _Code = ImageVector.Builder(
            name = "Code",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.7f, 15.9f)
                lineTo(4.8f, 12f)
                lineToRelative(3.9f, -3.9f)
                arcToRelative(0.984f, 0.984f, 0f, false, false, 0f, -1.4f)
                arcToRelative(0.984f, 0.984f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-4.59f, 4.59f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(4.59f, 4.6f)
                curveToRelative(0.39f, 0.39f, 1.01f, 0.39f, 1.4f, 0f)
                arcToRelative(0.984f, 0.984f, 0f, false, false, 0f, -1.4f)
                close()
                moveToRelative(6.6f, 0f)
                lineToRelative(3.9f, -3.9f)
                lineToRelative(-3.9f, -3.9f)
                arcToRelative(0.984f, 0.984f, 0f, false, true, 0f, -1.4f)
                arcToRelative(0.984f, 0.984f, 0f, false, true, 1.4f, 0f)
                lineToRelative(4.59f, 4.59f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                lineToRelative(-4.59f, 4.6f)
                arcToRelative(0.984f, 0.984f, 0f, false, true, -1.4f, 0f)
                arcToRelative(0.984f, 0.984f, 0f, false, true, 0f, -1.4f)
                close()
            }
        }.build()
        return _Code!!
    }

@Suppress("ObjectPropertyName")
private var _Code: ImageVector? = null
