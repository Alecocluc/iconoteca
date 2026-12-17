package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.StoreMallDirectory: ImageVector
    get() {
        if (_StoreMallDirectory != null) {
            return _StoreMallDirectory!!
        }
        _StoreMallDirectory = ImageVector.Builder(
            name = "StoreMallDirectory",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18.36f, 9f)
                lineToRelative(0.6f, 3f)
                horizontalLineTo(5.04f)
                lineToRelative(0.6f, -3f)
                horizontalLineToRelative(12.72f)
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(16f)
                verticalLineTo(4f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineTo(4f)
                lineToRelative(-1f, 5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-2f)
                lineToRelative(-1f, -5f)
                close()
                moveTo(6f, 18f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(4f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _StoreMallDirectory!!
    }

@Suppress("ObjectPropertyName")
private var _StoreMallDirectory: ImageVector? = null
