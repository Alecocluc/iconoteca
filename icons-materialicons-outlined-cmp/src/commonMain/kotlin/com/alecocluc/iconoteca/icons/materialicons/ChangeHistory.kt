package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ChangeHistory: ImageVector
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
                moveTo(12f, 4f)
                lineTo(2f, 20f)
                horizontalLineToRelative(20f)
                lineTo(12f, 4f)
                close()
            }
        }.build()
        return _ChangeHistory!!
    }

@Suppress("ObjectPropertyName")
private var _ChangeHistory: ImageVector? = null
