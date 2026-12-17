package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.InstagramLogo: ImageVector
    get() {
        if (_InstagramLogo != null) {
            return _InstagramLogo!!
        }
        _InstagramLogo = ImageVector.Builder(
            name = "InstagramLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 82f)
                arcToRelative(46f, 46f, 0f, true, false, 46f, 46f)
                arcTo(46.06f, 46.06f, 0f, false, false, 128f, 82f)
                close()
                moveToRelative(0f, 80f)
                arcToRelative(34f, 34f, 0f, true, true, 34f, -34f)
                arcTo(34f, 34f, 0f, false, true, 128f, 162f)
                close()
                moveTo(176f, 26f)
                horizontalLineTo(80f)
                arcTo(54.06f, 54.06f, 0f, false, false, 26f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(54.06f, 54.06f, 0f, false, false, 54f, 54f)
                horizontalLineToRelative(96f)
                arcToRelative(54.06f, 54.06f, 0f, false, false, 54f, -54f)
                verticalLineTo(80f)
                arcTo(54.06f, 54.06f, 0f, false, false, 176f, 26f)
                close()
                moveToRelative(42f, 150f)
                arcToRelative(42f, 42f, 0f, false, true, -42f, 42f)
                horizontalLineTo(80f)
                arcToRelative(42f, 42f, 0f, false, true, -42f, -42f)
                verticalLineTo(80f)
                arcTo(42f, 42f, 0f, false, true, 80f, 38f)
                horizontalLineToRelative(96f)
                arcToRelative(42f, 42f, 0f, false, true, 42f, 42f)
                close()
                moveTo(190f, 76f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 190f, 76f)
                close()
            }
        }.build()
        return _InstagramLogo!!
    }

@Suppress("ObjectPropertyName")
private var _InstagramLogo: ImageVector? = null
