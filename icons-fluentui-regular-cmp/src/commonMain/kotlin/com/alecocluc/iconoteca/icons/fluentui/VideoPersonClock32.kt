package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoPersonClock32: ImageVector
    get() {
        if (_VideoPersonClock32 != null) {
            return _VideoPersonClock32!!
        }
        _VideoPersonClock32 = ImageVector.Builder(
            name = "VideoPersonClock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.25f)
                verticalLineToRelative(17.5f)
                curveTo(2f, 25.55f, 3.46f, 27f, 5.25f, 27f)
                horizontalLineToRelative(9.96f)
                arcToRelative(8.94f, 8.94f, 0f, false, true, -0.59f, -2f)
                horizontalLineTo(10f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4.35f)
                curveToRelative(0.2f, -0.7f, 0.5f, -1.38f, 0.85f, -2f)
                horizontalLineToRelative(-5.2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 21.5f)
                verticalLineTo(25f)
                horizontalLineTo(5.25f)
                curveTo(4.56f, 25f, 4f, 24.44f, 4f, 23.75f)
                verticalLineTo(6.25f)
                curveTo(4f, 5.56f, 4.56f, 5f, 5.25f, 5f)
                horizontalLineToRelative(21.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(9.45f)
                curveToRelative(0.74f, 0.43f, 1.41f, 0.96f, 2f, 1.57f)
                verticalLineTo(6.25f)
                curveTo(30f, 4.45f, 28.54f, 3f, 26.75f, 3f)
                horizontalLineTo(5.25f)
                close()
                moveToRelative(14.49f, 12.32f)
                arcToRelative(5f, 5f, 0f, true, false, -7.47f, -6.64f)
                arcToRelative(5f, 5f, 0f, false, false, 7.47f, 6.64f)
                close()
                moveTo(13f, 12f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(3f, 11.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -15f, 0f)
                close()
                moveToRelative(8f, -4.25f)
                verticalLineTo(23f)
                horizontalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _VideoPersonClock32!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPersonClock32: ImageVector? = null
