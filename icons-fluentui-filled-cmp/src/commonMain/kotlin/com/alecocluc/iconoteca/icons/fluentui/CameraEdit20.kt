package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CameraEdit20: ImageVector
    get() {
        if (_CameraEdit20 != null) {
            return _CameraEdit20!!
        }
        _CameraEdit20 = ImageVector.Builder(
            name = "CameraEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.12f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.34f, 0.83f)
                lineTo(6.2f, 4f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineTo(8f)
                lineToRelative(0.06f, -0.35f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.12f, -0.46f, 0.34f, -0.9f, 0.64f, -1.26f)
                arcToRelative(4f, 4f, 0f, true, true, 4.82f, -4.83f)
                lineToRelative(0.21f, -0.22f)
                arcTo(2.87f, 2.87f, 0f, false, true, 18f, 8.7f)
                verticalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 4f)
                horizontalLineToRelative(-1.69f)
                lineToRelative(-0.58f, -1.16f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11.89f, 2f)
                horizontalLineTo(8.12f)
                close()
                moveTo(13f, 9.94f)
                arcTo(3f, 3f, 0f, true, false, 9.94f, 13f)
                lineTo(13f, 9.94f)
                close()
                moveToRelative(1.8f, -0.4f)
                lineToRelative(-4.82f, 4.84f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -0.58f, 1.02f)
                lineToRelative(-0.37f, 1.5f)
                arcToRelative(0.89f, 0.89f, 0f, false, false, 1.08f, 1.07f)
                lineToRelative(1.5f, -0.37f)
                curveToRelative(0.38f, -0.1f, 0.73f, -0.3f, 1.01f, -0.58f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, false, false, -2.64f, -2.64f)
                close()
            }
        }.build()
        return _CameraEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _CameraEdit20: ImageVector? = null
