package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoPerson48: ImageVector
    get() {
        if (_VideoPerson48 != null) {
            return _VideoPerson48!!
        }
        _VideoPerson48 = ImageVector.Builder(
            name = "VideoPerson48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 26f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(0f, -2.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 7f)
                close()
                moveTo(4f, 11.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 7.75f, 8f)
                horizontalLineToRelative(32.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 44f, 11.75f)
                verticalLineToRelative(24.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 40.25f, 40f)
                horizontalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 4f, 36.25f)
                verticalLineToRelative(-24.5f)
                close()
                moveToRelative(3.75f, -1.25f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(24.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineTo(14f)
                verticalLineToRelative(-6.25f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(6.25f)
                horizontalLineToRelative(6.25f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-24.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(7.75f)
                close()
                moveToRelative(23.75f, 27f)
                verticalLineToRelative(-6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-13.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.25f)
                horizontalLineToRelative(15f)
                close()
            }
        }.build()
        return _VideoPerson48!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPerson48: ImageVector? = null
