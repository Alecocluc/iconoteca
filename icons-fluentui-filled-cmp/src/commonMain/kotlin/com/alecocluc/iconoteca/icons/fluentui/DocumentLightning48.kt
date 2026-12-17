package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentLightning48: ImageVector
    get() {
        if (_DocumentLightning48 != null) {
            return _DocumentLightning48!!
        }
        _DocumentLightning48 = ImageVector.Builder(
            name = "DocumentLightning48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.3f, 24f)
                arcToRelative(1f, 1f, 0f, false, true, 0.86f, 1.49f)
                lineTo(15.5f, 32f)
                horizontalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.13f, 2.49f)
                lineTo(9.97f, 45.5f)
                curveToRelative(-1f, 1.15f, -2.88f, 0.17f, -2.51f, -1.32f)
                lineTo(9f, 38f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, -1.42f)
                lineToRelative(5.63f, -12f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, -0.58f)
                horizontalLineToRelative(9.66f)
                close()
                moveToRelative(5.7f, -8.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 27.75f, 19f)
                horizontalLineTo(40f)
                verticalLineToRelative(22f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(13.95f)
                lineToRelative(7.18f, -8.2f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.22f, -5.78f)
                lineToRelative(2f, -3.55f)
                arcTo(3f, 3f, 0f, false, false, 18.28f, 22f)
                horizontalLineTo(8.63f)
                arcToRelative(3f, 3f, 0f, false, false, -0.63f, 0.07f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(13f)
                verticalLineToRelative(11.25f)
                close()
                moveToRelative(15.46f, 1.25f)
                horizontalLineTo(27.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(4.46f)
                lineTo(39.46f, 16.5f)
                close()
            }
        }.build()
        return _DocumentLightning48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentLightning48: ImageVector? = null
