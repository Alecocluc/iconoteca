package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoBluetooth24: ImageVector
    get() {
        if (_VideoBluetooth24 != null) {
            return _VideoBluetooth24!!
        }
        _VideoBluetooth24 = ImageVector.Builder(
            name = "VideoBluetooth24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.25f)
                curveTo(3f, 5.45f, 4.46f, 4f, 6.25f, 4f)
                horizontalLineToRelative(6.5f)
                curveTo(14.55f, 4f, 16f, 5.46f, 16f, 7.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(7.69f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.3f, -2.33f)
                lineToRelative(-0.8f, -0.67f)
                lineToRelative(0.8f, -0.67f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0.15f, -2.52f)
                lineToRelative(-3f, -3.25f)
                curveToRelative(-0.4f, -0.43f, -0.98f, -0.62f, -1.54f, -0.54f)
                verticalLineToRelative(-0.77f)
                close()
                moveToRelative(17.26f, 9.44f)
                lineTo(17f, 14.44f)
                verticalLineTo(7.56f)
                lineToRelative(3.26f, -2.25f)
                curveToRelative(1.16f, -0.8f, 2.74f, 0.03f, 2.74f, 1.44f)
                verticalLineToRelative(8.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.74f, 1.44f)
                close()
                moveTo(3.8f, 9.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.3f, 0.51f)
                verticalLineToRelative(3.07f)
                lineToRelative(-0.76f, -0.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 1.14f)
                lineTo(2.5f, 14.8f)
                verticalLineToRelative(0.42f)
                lineTo(0.76f, 16.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.98f, 1.14f)
                lineToRelative(0.76f, -0.64f)
                verticalLineToRelative(3.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.3f, 0.5f)
                lineToRelative(3f, -3.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.06f, -1.08f)
                lineTo(5.06f, 15f)
                lineToRelative(1.68f, -1.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.06f, -1.08f)
                lineToRelative(-3f, -3.25f)
                close()
                moveToRelative(1.37f, 7.83f)
                lineTo(4f, 18.33f)
                verticalLineToRelative(-2.26f)
                lineToRelative(1.17f, 1f)
                close()
                moveTo(4f, 11.67f)
                lineToRelative(1.17f, 1.26f)
                lineToRelative(-1.17f, 1f)
                verticalLineToRelative(-2.26f)
                close()
            }
        }.build()
        return _VideoBluetooth24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoBluetooth24: ImageVector? = null
