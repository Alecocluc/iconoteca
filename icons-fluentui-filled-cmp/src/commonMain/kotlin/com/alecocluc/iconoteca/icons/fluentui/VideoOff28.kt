package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoOff28: ImageVector
    get() {
        if (_VideoOff28 != null) {
            return _VideoOff28!!
        }
        _VideoOff28 = ImageVector.Builder(
            name = "VideoOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.8f, 2.8f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 9.74f)
                verticalLineToRelative(8.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 22f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.82f, 0f, 3.33f, -1.3f, 3.68f, -3.01f)
                lineToRelative(6.79f, 6.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.07f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(9.18f, 6f)
                lineTo(18f, 14.82f)
                verticalLineTo(9.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 14.25f, 6f)
                horizontalLineTo(9.18f)
                close()
                moveTo(19f, 15.82f)
                lineToRelative(5.18f, 5.17f)
                curveToRelative(0.93f, 0.04f, 1.82f, -0.7f, 1.82f, -1.75f)
                verticalLineTo(8.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.75f, -1.44f)
                lineTo(19f, 10.25f)
                verticalLineToRelative(5.57f)
                close()
            }
        }.build()
        return _VideoOff28!!
    }

@Suppress("ObjectPropertyName")
private var _VideoOff28: ImageVector? = null
