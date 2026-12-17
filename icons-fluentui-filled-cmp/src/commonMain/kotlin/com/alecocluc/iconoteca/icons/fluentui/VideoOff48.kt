package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoOff48: ImageVector
    get() {
        if (_VideoOff48 != null) {
            return _VideoOff48!!
        }
        _VideoOff48 = ImageVector.Builder(
            name = "VideoOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(30.93f, 32.7f)
                lineToRelative(10.94f, 10.93f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(6.13f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineToRelative(4.11f, 4.12f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -4.48f, 6f)
                verticalLineToRelative(15.5f)
                curveTo(4f, 35.2f, 6.8f, 38f, 10.25f, 38f)
                horizontalLineToRelative(14.5f)
                curveToRelative(3.13f, 0f, 5.72f, -2.3f, 6.18f, -5.3f)
                close()
                moveToRelative(13.07f, 0.04f)
                arcTo(3.25f, 3.25f, 0f, false, true, 40.6f, 36f)
                lineTo(33f, 28.4f)
                verticalLineTo(16.66f)
                lineToRelative(5.9f, -4.08f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 5.1f, 2.68f)
                verticalLineToRelative(17.48f)
                close()
                moveTo(31f, 16.25f)
                verticalLineTo(26.4f)
                lineTo(14.6f, 10f)
                horizontalLineToRelative(10.15f)
                curveTo(28.2f, 10f, 31f, 12.8f, 31f, 16.25f)
                close()
            }
        }.build()
        return _VideoOff48!!
    }

@Suppress("ObjectPropertyName")
private var _VideoOff48: ImageVector? = null
