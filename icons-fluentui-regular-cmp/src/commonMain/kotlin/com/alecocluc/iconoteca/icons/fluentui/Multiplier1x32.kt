package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Multiplier1x32: ImageVector
    get() {
        if (_Multiplier1x32 != null) {
            return _Multiplier1x32!!
        }
        _Multiplier1x32 = ImageVector.Builder(
            name = "Multiplier1x32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 10f)
                arcToRelative(1f, 1f, 0f, false, false, -1.79f, -0.62f)
                verticalLineToRelative(0.01f)
                arcToRelative(4.52f, 4.52f, 0f, false, true, -0.2f, 0.23f)
                arcToRelative(13.26f, 13.26f, 0f, false, true, -3.02f, 2.52f)
                arcTo(1f, 1f, 0f, false, false, 9f, 13.86f)
                curveToRelative(0.77f, -0.46f, 1.44f, -0.97f, 1.99f, -1.44f)
                verticalLineTo(22f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(10f)
                close()
                moveToRelative(4.7f, 6.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.4f)
                lineToRelative(1.79f, 1.8f)
                lineToRelative(-1.8f, 1.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(1.79f, -1.79f)
                lineToRelative(1.8f, 1.8f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineToRelative(-1.79f, -1.79f)
                lineToRelative(1.8f, -1.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineToRelative(-1.79f, 1.79f)
                lineToRelative(-1.8f, -1.8f)
                close()
            }
        }.build()
        return _Multiplier1x32!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier1x32: ImageVector? = null
