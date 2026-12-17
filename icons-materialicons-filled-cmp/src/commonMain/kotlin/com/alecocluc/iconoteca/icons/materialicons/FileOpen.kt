package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.FileOpen: ImageVector
    get() {
        if (_FileOpen != null) {
            return _FileOpen!!
        }
        _FileOpen = ImageVector.Builder(
            name = "FileOpen",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.89f, 2f, 1.99f, 2f)
                horizontalLineTo(15f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(5f)
                verticalLineTo(8f)
                lineToRelative(-6f, -6f)
                close()
                moveToRelative(-1f, 7f)
                verticalLineTo(3.5f)
                lineTo(18.5f, 9f)
                horizontalLineTo(13f)
                close()
                moveToRelative(4f, 12.66f)
                verticalLineTo(16f)
                horizontalLineToRelative(5.66f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2.24f)
                lineToRelative(2.95f, 2.95f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(19f, 19.41f)
                verticalLineToRelative(2.24f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _FileOpen!!
    }

@Suppress("ObjectPropertyName")
private var _FileOpen: ImageVector? = null
