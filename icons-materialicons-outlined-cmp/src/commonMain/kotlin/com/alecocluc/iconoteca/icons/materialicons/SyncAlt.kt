package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SyncAlt: ImageVector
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
                moveTo(7.41f, 13.41f)
                lineTo(6f, 12f)
                lineToRelative(-4f, 4f)
                lineToRelative(4f, 4f)
                lineToRelative(1.41f, -1.41f)
                lineTo(5.83f, 17f)
                horizontalLineTo(21f)
                verticalLineToRelative(-2f)
                horizontalLineTo(5.83f)
                close()
                moveToRelative(9.18f, -2.82f)
                lineTo(18f, 12f)
                lineToRelative(4f, -4f)
                lineToRelative(-4f, -4f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(18.17f, 7f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(15.17f)
                close()
            }
        }.build()
        return _SyncAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SyncAlt: ImageVector? = null
