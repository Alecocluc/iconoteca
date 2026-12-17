package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoClipOff24: ImageVector
    get() {
        if (_VideoClipOff24 != null) {
            return _VideoClipOff24!!
        }
        _VideoClipOff24 = ImageVector.Builder(
            name = "VideoClipOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.7f, 0.7f)
                arcTo(3.24f, 3.24f, 0f, false, false, 2f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(2f, 19.55f, 3.46f, 21f, 5.25f, 21f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.36f, 0f, 0.7f, -0.06f, 1.02f, -0.16f)
                lineToRelative(0.95f, 0.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(9.84f, 11.96f)
                lineToRelative(-2.64f, 1.45f)
                arcTo(1f, 1f, 0f, false, true, 9f, 14.75f)
                verticalLineToRelative(-4.69f)
                lineToRelative(4.12f, 4.12f)
                close()
                moveToRelative(2.36f, -3.06f)
                arcToRelative(1f, 1f, 0f, false, true, 0.31f, 1.5f)
                lineToRelative(6.07f, 6.06f)
                curveToRelative(0.1f, -0.3f, 0.14f, -0.6f, 0.14f, -0.93f)
                verticalLineTo(6.25f)
                curveTo(22f, 4.45f, 20.54f, 3f, 18.75f, 3f)
                horizontalLineTo(6.18f)
                lineToRelative(6.69f, 6.69f)
                lineToRelative(2.61f, 1.43f)
                close()
            }
        }.build()
        return _VideoClipOff24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClipOff24: ImageVector? = null
