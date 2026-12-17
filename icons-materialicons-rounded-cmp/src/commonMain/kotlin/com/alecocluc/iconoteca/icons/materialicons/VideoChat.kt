package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.VideoChat: ImageVector
    get() {
        if (_VideoChat != null) {
            return _VideoChat!!
        }
        _VideoChat = ImageVector.Builder(
            name = "VideoChat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(2f, 19.58f)
                curveToRelative(0f, 0.89f, 1.08f, 1.34f, 1.71f, 0.71f)
                lineTo(6f, 18f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-3.85f, 10.15f)
                lineTo(15f, 11.01f)
                verticalLineTo(13f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(8f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(1.99f)
                lineToRelative(1.15f, -1.14f)
                curveToRelative(0.31f, -0.32f, 0.85f, -0.09f, 0.85f, 0.35f)
                verticalLineToRelative(3.59f)
                curveToRelative(0f, 0.45f, -0.54f, 0.68f, -0.85f, 0.36f)
                close()
            }
        }.build()
        return _VideoChat!!
    }

@Suppress("ObjectPropertyName")
private var _VideoChat: ImageVector? = null
