package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoPeople32: ImageVector
    get() {
        if (_VideoPeople32 != null) {
            return _VideoPeople32!!
        }
        _VideoPeople32 = ImageVector.Builder(
            name = "VideoPeople32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 10.5f, 3f)
                horizontalLineToRelative(15f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 7.5f)
                verticalLineToRelative(10f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-6.3f)
                arcToRelative(4.42f, 4.42f, 0f, false, false, -3.2f, -2.42f)
                verticalLineTo(18f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(1.5f)
                curveToRelative(0.6f, -0.46f, 1f, -1.18f, 1f, -2f)
                verticalLineToRelative(-10f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 5f)
                horizontalLineToRelative(-15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8f, 7.5f)
                verticalLineToRelative(0.31f)
                curveToRelative(-0.73f, 0.24f, -1.4f, 0.6f, -2f, 1.07f)
                verticalLineTo(7.5f)
                close()
                moveTo(15.2f, 21f)
                curveToRelative(0.83f, 0f, 1.67f, 0.37f, 2.21f, 1f)
                curveToRelative(0.43f, 0.49f, 0.68f, 1.13f, 0.63f, 1.87f)
                curveToRelative(-0.13f, 2.08f, -0.92f, 3.68f, -2.4f, 4.73f)
                curveTo(14.2f, 29.61f, 12.26f, 30f, 10f, 30f)
                curveToRelative(-2.25f, 0f, -4.16f, -0.38f, -5.57f, -1.39f)
                curveToRelative(-1.46f, -1.03f, -2.22f, -2.61f, -2.41f, -4.65f)
                curveTo(1.85f, 22.22f, 3.35f, 21f, 4.87f, 21f)
                horizontalLineTo(15.2f)
                close()
                moveToRelative(6.3f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, 7f)
                close()
                moveTo(15f, 14f)
                arcToRelative(5f, 5f, 0f, true, true, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                close()
            }
        }.build()
        return _VideoPeople32!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPeople32: ImageVector? = null
