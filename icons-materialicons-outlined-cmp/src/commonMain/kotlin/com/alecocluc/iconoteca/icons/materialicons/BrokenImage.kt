package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.BrokenImage: ImageVector
    get() {
        if (_BrokenImage != null) {
            return _BrokenImage!!
        }
        _BrokenImage = ImageVector.Builder(
            name = "BrokenImage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 16f)
                horizontalLineTo(5f)
                verticalLineToRelative(-4.58f)
                lineToRelative(0.99f, 0.99f)
                lineToRelative(4f, -4f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -3.99f)
                lineTo(19f, 12.43f)
                verticalLineTo(19f)
                close()
                moveToRelative(0f, -9.41f)
                lineToRelative(-1.01f, -1.01f)
                lineToRelative(-4f, 4.01f)
                lineToRelative(-4f, -4f)
                lineToRelative(-4f, 4f)
                lineToRelative(-0.99f, -1f)
                verticalLineTo(5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(4.59f)
                close()
            }
        }.build()
        return _BrokenImage!!
    }

@Suppress("ObjectPropertyName")
private var _BrokenImage: ImageVector? = null
