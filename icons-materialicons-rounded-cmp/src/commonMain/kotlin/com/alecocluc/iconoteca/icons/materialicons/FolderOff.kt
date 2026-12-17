package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FolderOff: ImageVector
    get() {
        if (_FolderOff != null) {
            return _FolderOff!!
        }
        _FolderOff = ImageVector.Builder(
            name = "FolderOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.81f, 2.81f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                curveTo(1f, 3.2f, 1f, 3.83f, 1.39f, 4.22f)
                lineToRelative(0.85f, 0.85f)
                curveToRelative(-0.14f, 0.28f, -0.23f, 0.59f, -0.23f, 0.93f)
                lineTo(2f, 18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(13.17f)
                lineToRelative(2.61f, 2.61f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
                moveTo(20f, 6f)
                horizontalLineToRelative(-8f)
                lineToRelative(-1.41f, -1.41f)
                curveTo(10.21f, 4.21f, 9.7f, 4f, 9.17f, 4f)
                horizontalLineTo(6.83f)
                lineToRelative(14.93f, 14.93f)
                curveToRelative(0.15f, -0.28f, 0.24f, -0.59f, 0.24f, -0.93f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
            }
        }.build()
        return _FolderOff!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOff: ImageVector? = null
