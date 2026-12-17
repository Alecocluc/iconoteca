package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoChat48: ImageVector
    get() {
        if (_VideoChat48 != null) {
            return _VideoChat48!!
        }
        _VideoChat48 = ImageVector.Builder(
            name = "VideoChat48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 10f)
                arcTo(6.25f, 6.25f, 0f, false, false, 4f, 16.25f)
                verticalLineToRelative(7.37f)
                curveToRelative(0.75f, -0.72f, 1.6f, -1.35f, 2.5f, -1.88f)
                verticalLineToRelative(-5.49f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(15.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(15.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.74f, 3.75f)
                curveToRelative(-0.17f, 0.87f, -0.42f, 1.7f, -0.76f, 2.5f)
                horizontalLineToRelative(0.75f)
                curveTo(29.2f, 38f, 32f, 35.2f, 32f, 31.75f)
                verticalLineToRelative(-1.1f)
                lineToRelative(6.9f, 4.77f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 5.1f, -2.68f)
                verticalLineTo(15.26f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -5.1f, -2.68f)
                lineTo(32f, 17.35f)
                verticalLineToRelative(-1.1f)
                curveTo(32f, 12.8f, 29.2f, 10f, 25.75f, 10f)
                horizontalLineToRelative(-15.5f)
                close()
                moveTo(32f, 20.39f)
                lineToRelative(8.33f, -5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.17f, 0.62f)
                verticalLineToRelative(17.48f)
                curveToRelative(0f, 0.6f, -0.68f, 0.96f, -1.17f, 0.62f)
                lineTo(32f, 27.61f)
                verticalLineTo(20.4f)
                close()
                moveTo(13f, 22f)
                arcToRelative(11f, 11f, 0f, true, true, -5.26f, 20.66f)
                lineToRelative(-4.52f, 1.3f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -1.18f, -1.18f)
                lineToRelative(1.3f, -4.52f)
                arcTo(11f, 11f, 0f, false, true, 13f, 22f)
                close()
                moveToRelative(4f, 8f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                close()
                moveToRelative(-8f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _VideoChat48!!
    }

@Suppress("ObjectPropertyName")
private var _VideoChat48: ImageVector? = null
