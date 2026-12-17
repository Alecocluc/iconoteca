package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoOff16: ImageVector
    get() {
        if (_VideoOff16 != null) {
            return _VideoOff16!!
        }
        _VideoOff16 = ImageVector.Builder(
            name = "VideoOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10f, 10.7f)
                lineToRelative(4.15f, 4.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(2.5f, 3.21f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 5.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 13f)
                horizontalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.3f)
                close()
                moveToRelative(0.92f, -1.9f)
                lineToRelative(3.16f, 3.16f)
                curveToRelative(0.5f, -0.15f, 0.92f, -0.6f, 0.92f, -1.21f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -1f, -1.14f, -1.6f, -1.96f, -1.03f)
                lineTo(10.9f, 5.7f)
                lineToRelative(0.02f, 0.28f)
                verticalLineTo(8.8f)
                close()
                moveTo(5.12f, 3f)
                lineTo(10f, 7.88f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 3f)
                horizontalLineTo(5.12f)
                close()
            }
        }.build()
        return _VideoOff16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoOff16: ImageVector? = null
