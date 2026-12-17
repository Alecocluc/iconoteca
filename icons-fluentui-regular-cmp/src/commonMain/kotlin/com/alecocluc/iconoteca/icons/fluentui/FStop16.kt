package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FStop16: ImageVector
    get() {
        if (_FStop16 != null) {
            return _FStop16!!
        }
        _FStop16 = ImageVector.Builder(
            name = "FStop16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.84f, 3.84f)
                arcToRelative(2.17f, 2.17f, 0f, false, true, 2.72f, -1.73f)
                lineToRelative(0.8f, 0.22f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.27f, -0.96f)
                lineToRelative(-0.8f, -0.22f)
                arcToRelative(3.17f, 3.17f, 0f, false, false, -3.97f, 2.53f)
                lineTo(7.3f, 7f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(2.65f)
                lineToRelative(-0.53f, 3.18f)
                arcToRelative(2.17f, 2.17f, 0f, false, true, -3.19f, 1.55f)
                lineToRelative(-0.69f, -0.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.48f, 0.88f)
                lineToRelative(0.69f, 0.38f)
                arcToRelative(3.17f, 3.17f, 0f, false, false, 4.66f, -2.25f)
                lineTo(8.16f, 8f)
                horizontalLineToRelative(2.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8.32f)
                lineToRelative(0.52f, -3.16f)
                close()
            }
        }.build()
        return _FStop16!!
    }

@Suppress("ObjectPropertyName")
private var _FStop16: ImageVector? = null
