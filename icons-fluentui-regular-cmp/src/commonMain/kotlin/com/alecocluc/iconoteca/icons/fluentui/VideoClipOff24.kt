package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoClipOff24: ImageVector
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
                moveTo(18.44f, 19.5f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.47f, 0.18f, -0.9f, 0.48f, -1.2f)
                lineTo(9f, 10.05f)
                verticalLineToRelative(4.69f)
                arcToRelative(1f, 1f, 0f, false, false, 1.48f, 0.88f)
                lineToRelative(2.64f, -1.45f)
                lineToRelative(5.32f, 5.32f)
                close()
                moveToRelative(-5.57f, -9.81f)
                lineToRelative(2.92f, 2.92f)
                arcToRelative(1f, 1f, 0f, false, false, -0.3f, -1.49f)
                lineTo(12.86f, 9.7f)
                close()
                moveToRelative(7.63f, -3.44f)
                verticalLineToRelative(11.07f)
                lineToRelative(1.36f, 1.36f)
                curveToRelative(0.1f, -0.3f, 0.14f, -0.6f, 0.14f, -0.93f)
                verticalLineTo(6.25f)
                curveTo(22f, 4.45f, 20.54f, 3f, 18.75f, 3f)
                horizontalLineTo(6.18f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(11.07f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                close()
            }
        }.build()
        return _VideoClipOff24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClipOff24: ImageVector? = null
