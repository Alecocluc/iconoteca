package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ChangeHistory: ImageVector
    get() {
        if (_ChangeHistory != null) {
            return _ChangeHistory!!
        }
        _ChangeHistory = ImageVector.Builder(
            name = "ChangeHistory",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7.77f)
                lineTo(18.39f, 18f)
                horizontalLineTo(5.61f)
                lineTo(12f, 7.77f)
                moveToRelative(-0.85f, -2.41f)
                lineToRelative(-8.2f, 13.11f)
                curveToRelative(-0.41f, 0.67f, 0.07f, 1.53f, 0.85f, 1.53f)
                horizontalLineToRelative(16.4f)
                arcToRelative(1f, 1f, 0f, false, false, 0.85f, -1.53f)
                lineToRelative(-8.2f, -13.11f)
                arcToRelative(1f, 1f, 0f, false, false, -1.7f, 0f)
                close()
            }
        }.build()
        return _ChangeHistory!!
    }

@Suppress("ObjectPropertyName")
private var _ChangeHistory: ImageVector? = null
