package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoOff28: ImageVector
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
                horizontalLineToRelative(9.5f)
                curveToRelative(1.54f, 0f, 2.86f, -0.93f, 3.44f, -2.25f)
                lineToRelative(6.03f, 6.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(14.2f, 16.32f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.23f, 1.96f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(0.69f)
                lineToRelative(11.04f, 11.04f)
                close()
                moveTo(9.18f, 6f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(4.57f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(4.57f)
                lineToRelative(1.5f, 1.5f)
                verticalLineToRelative(-3.75f)
                lineToRelative(5.1f, -3.52f)
                curveToRelative(0.17f, -0.12f, 0.4f, 0f, 0.4f, 0.2f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.31f, -0.4f, 0.2f)
                lineToRelative(-4.75f, -3.29f)
                lineTo(24.18f, 21f)
                curveToRelative(0.93f, 0.04f, 1.82f, -0.7f, 1.82f, -1.75f)
                verticalLineTo(8.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.75f, -1.44f)
                lineTo(19f, 10.25f)
                verticalLineToRelative(-0.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 15.25f, 6f)
                horizontalLineTo(9.18f)
                close()
            }
        }.build()
        return _VideoOff28!!
    }

@Suppress("ObjectPropertyName")
private var _VideoOff28: ImageVector? = null
