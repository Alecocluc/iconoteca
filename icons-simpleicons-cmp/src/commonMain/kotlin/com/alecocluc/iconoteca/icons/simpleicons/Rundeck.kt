package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rundeck: ImageVector
    get() {
        if (_Rundeck != null) {
            return _Rundeck!!
        }
        _Rundeck = ImageVector.Builder(
            name = "Rundeck",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.35f, 4.8f)
                lineTo(16.325f, 0f)
                horizontalLineTo(0.115f)
                lineTo(3.14f, 4.8f)
                horizontalLineToRelative(16.21f)
                close()
                moveTo(0.115f, 24f)
                horizontalLineToRelative(16.21f)
                lineToRelative(3.025f, -4.8f)
                horizontalLineTo(3.14f)
                lineTo(0.115f, 24f)
                close()
                moveTo(6.163f, 9.6f)
                horizontalLineToRelative(16.21f)
                lineToRelative(1.512f, 2.4f)
                lineToRelative(-1.512f, 2.4f)
                horizontalLineTo(6.163f)
                lineTo(7.675f, 12f)
                lineTo(6.163f, 9.6f)
                close()
            }
        }.build()
        return _Rundeck!!
    }

@Suppress("ObjectPropertyName")
private var _Rundeck: ImageVector? = null
