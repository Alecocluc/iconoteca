package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.BackupTable: ImageVector
    get() {
        if (_BackupTable != null) {
            return _BackupTable!!
        }
        _BackupTable = ImageVector.Builder(
            name = "BackupTable",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 6f)
                verticalLineToRelative(14f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(16f)
                verticalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 2f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                verticalLineTo(2f)
                close()
                moveTo(9f, 16f)
                horizontalLineTo(4f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(0f, -7f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _BackupTable!!
    }

@Suppress("ObjectPropertyName")
private var _BackupTable: ImageVector? = null
