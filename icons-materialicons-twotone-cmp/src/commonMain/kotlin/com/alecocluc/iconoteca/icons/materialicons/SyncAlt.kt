package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SyncAlt: ImageVector
    get() {
        if (_SyncAlt != null) {
            return _SyncAlt!!
        }
        _SyncAlt = ImageVector.Builder(
            name = "SyncAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18f, 12f)
                lineToRelative(4f, -4f)
                lineToRelative(-4f, -4f)
                verticalLineToRelative(3f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(15f)
                close()
                moveTo(6f, 12f)
                lineToRelative(-4f, 4f)
                lineToRelative(4f, 4f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(-2f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _SyncAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SyncAlt: ImageVector? = null
