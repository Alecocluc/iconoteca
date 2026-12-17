package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoOff16: ImageVector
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
                moveToRelative(10.8f, 11.5f)
                lineToRelative(3.35f, 3.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(2.5f, 3.21f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 5.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 13f)
                horizontalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.3f, -1.5f)
                close()
                moveToRelative(-0.81f, -0.8f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8.5f, 12f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 10.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.76f, 0.57f, -1.4f, 1.3f, -1.49f)
                lineTo(10f, 10.7f)
                close()
                moveTo(10f, 5.5f)
                verticalLineToRelative(2.38f)
                lineToRelative(1f, 1f)
                verticalLineTo(6.84f)
                lineToRelative(2.6f, -1.8f)
                curveToRelative(0.17f, -0.1f, 0.4f, 0.01f, 0.4f, 0.21f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineToRelative(-1.7f, -1.17f)
                lineToRelative(2.18f, 2.18f)
                curveToRelative(0.5f, -0.15f, 0.92f, -0.6f, 0.92f, -1.21f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -1f, -1.14f, -1.6f, -1.96f, -1.03f)
                lineTo(11f, 5.62f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.5f, 3f)
                horizontalLineTo(5.12f)
                lineToRelative(1f, 1f)
                horizontalLineTo(8.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _VideoOff16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoOff16: ImageVector? = null
