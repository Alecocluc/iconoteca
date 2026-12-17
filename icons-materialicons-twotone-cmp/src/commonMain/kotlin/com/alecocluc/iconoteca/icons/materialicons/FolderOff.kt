package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FolderOff: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(15.17f, 18f)
                lineTo(4f, 6.83f)
                verticalLineTo(18f)
                close()
                moveToRelative(-4f, -10f)
                lineTo(20f, 17.17f)
                verticalLineTo(8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(0.69f, 3.51f)
                lineToRelative(1.56f, 1.56f)
                curveToRelative(-0.15f, 0.28f, -0.24f, 0.59f, -0.24f, 0.93f)
                lineTo(2f, 18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(13.17f)
                lineToRelative(3.31f, 3.31f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.1f, 2.1f)
                lineTo(0.69f, 3.51f)
                close()
                moveTo(15.17f, 18f)
                horizontalLineTo(4f)
                verticalLineTo(6.83f)
                lineTo(15.17f, 18f)
                close()
                moveTo(20f, 6f)
                horizontalLineToRelative(-8f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(7.17f)
                lineToRelative(4f, 4f)
                horizontalLineTo(20f)
                verticalLineToRelative(9.17f)
                lineToRelative(1.76f, 1.76f)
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
