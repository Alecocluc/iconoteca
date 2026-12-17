package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoSettings32: ImageVector
    get() {
        if (_VideoSettings32 != null) {
            return _VideoSettings32!!
        }
        _VideoSettings32 = ImageVector.Builder(
            name = "VideoSettings32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 9.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 5f)
                horizontalLineToRelative(10f)
                arcTo(4.5f, 4.5f, 0f, false, true, 21f, 9.5f)
                verticalLineToRelative(11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.18f, 4.3f)
                arcTo(9f, 9f, 0f, false, false, 2f, 17.34f)
                verticalLineTo(9.5f)
                close()
                moveToRelative(28f, -0.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.53f, -1.85f)
                lineTo(22.5f, 9.64f)
                verticalLineToRelative(10.72f)
                lineToRelative(3.97f, 2.74f)
                arcTo(2.25f, 2.25f, 0f, false, false, 30f, 21.25f)
                verticalLineTo(8.75f)
                close()
                moveTo(4.34f, 19.04f)
                curveToRelative(0.26f, 0.84f, -0.25f, 1.73f, -1.11f, 1.92f)
                lineToRelative(-1.54f, 0.36f)
                arcToRelative(7.52f, 7.52f, 0f, false, false, -0.04f, 3.18f)
                lineToRelative(1.7f, 0.43f)
                curveToRelative(0.83f, 0.2f, 1.33f, 1.06f, 1.1f, 1.89f)
                lineToRelative(-0.5f, 1.72f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 2.75f, 1.6f)
                lineToRelative(1.26f, -1.3f)
                curveToRelative(0.6f, -0.62f, 1.6f, -0.62f, 2.2f, 0f)
                lineToRelative(1.23f, 1.27f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 2.73f, -1.63f)
                lineToRelative(-0.46f, -1.52f)
                arcToRelative(1.52f, 1.52f, 0f, false, true, 1.11f, -1.92f)
                lineToRelative(1.54f, -0.35f)
                arcToRelative(7.52f, 7.52f, 0f, false, false, 0.04f, -3.2f)
                lineToRelative(-1.7f, -0.42f)
                arcToRelative(1.52f, 1.52f, 0f, false, true, -1.1f, -1.89f)
                lineToRelative(0.5f, -1.72f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -2.75f, -1.6f)
                lineToRelative(-1.26f, 1.3f)
                curveToRelative(-0.6f, 0.62f, -1.6f, 0.62f, -2.2f, 0f)
                lineTo(6.62f, 15.9f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -2.73f, 1.63f)
                lineToRelative(0.46f, 1.52f)
                close()
                moveTo(11f, 23f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _VideoSettings32!!
    }

@Suppress("ObjectPropertyName")
private var _VideoSettings32: ImageVector? = null
