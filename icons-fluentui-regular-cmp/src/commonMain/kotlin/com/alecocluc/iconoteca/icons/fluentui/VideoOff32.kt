package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoOff32: ImageVector
    get() {
        if (_VideoOff32 != null) {
            return _VideoOff32!!
        }
        _VideoOff32 = ImageVector.Builder(
            name = "VideoOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.7f, 23.12f)
                lineToRelative(6.6f, 6.59f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineTo(4.87f, 6.3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 10.5f)
                verticalLineToRelative(11f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(11f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.2f, -2.88f)
                close()
                moveToRelative(-1.7f, -1.7f)
                verticalLineToRelative(0.08f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 21.5f)
                verticalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 8f)
                horizontalLineToRelative(0.09f)
                lineTo(20f, 21.41f)
                close()
                moveToRelative(0f, -10.92f)
                verticalLineToRelative(5.96f)
                lineToRelative(2f, 2f)
                verticalLineToRelative(-5.04f)
                lineToRelative(5.6f, -3.87f)
                curveToRelative(0.17f, -0.12f, 0.4f, 0f, 0.4f, 0.2f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineToRelative(-5.22f, -3.6f)
                lineToRelative(5.64f, 5.63f)
                arcTo(2.25f, 2.25f, 0f, false, false, 30f, 22.25f)
                verticalLineTo(9.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.53f, -1.85f)
                lineTo(22f, 11f)
                verticalLineToRelative(-0.49f)
                arcTo(4.5f, 4.5f, 0f, false, false, 17.5f, 6f)
                horizontalLineTo(9.54f)
                lineToRelative(2f, 2f)
                horizontalLineToRelative(5.96f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                close()
            }
        }.build()
        return _VideoOff32!!
    }

@Suppress("ObjectPropertyName")
private var _VideoOff32: ImageVector? = null
