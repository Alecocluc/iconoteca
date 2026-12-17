package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Upgrade: ImageVector
    get() {
        if (_Upgrade != null) {
            return _Upgrade!!
        }
        _Upgrade = ImageVector.Builder(
            name = "Upgrade",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 18f)
                verticalLineToRelative(2f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(8f)
                close()
                moveTo(11f, 7.99f)
                verticalLineTo(16f)
                horizontalLineToRelative(2f)
                verticalLineTo(7.99f)
                horizontalLineToRelative(3f)
                lineTo(12f, 4f)
                lineTo(8f, 7.99f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _Upgrade!!
    }

@Suppress("ObjectPropertyName")
private var _Upgrade: ImageVector? = null
