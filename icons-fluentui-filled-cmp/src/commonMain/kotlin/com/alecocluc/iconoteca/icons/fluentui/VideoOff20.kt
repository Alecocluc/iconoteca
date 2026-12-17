package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoOff20: ImageVector
    get() {
        if (_VideoOff20 != null) {
            return _VideoOff20!!
        }
        _VideoOff20 = ImageVector.Builder(
            name = "VideoOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.48f, 1.48f)
                arcTo(3f, 3f, 0f, false, false, 2f, 7f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, false, 2.93f, -2.36f)
                lineToRelative(4.22f, 4.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(14f, 11.88f)
                lineToRelative(3.08f, 3.07f)
                curveToRelative(0.5f, -0.14f, 0.92f, -0.6f, 0.92f, -1.2f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -1f, -1.13f, -1.6f, -1.96f, -1.03f)
                lineTo(14f, 6.63f)
                verticalLineToRelative(5.25f)
                close()
                moveTo(6.12f, 4f)
                lineTo(13f, 10.88f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6.12f)
                close()
            }
        }.build()
        return _VideoOff20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoOff20: ImageVector? = null
