package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoAdd24: ImageVector
    get() {
        if (_VideoAdd24 != null) {
            return _VideoAdd24!!
        }
        _VideoAdd24 = ImageVector.Builder(
            name = "VideoAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.25f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(6.5f)
                curveTo(13.55f, 4f, 15f, 5.46f, 15f, 7.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.35f, -0.83f, 2.51f, -2f, 3f)
                verticalLineToRelative(-0.25f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -11f, -4.69f)
                verticalLineTo(7.25f)
                close()
                moveToRelative(17.26f, 9.44f)
                lineTo(16f, 14.44f)
                verticalLineTo(7.56f)
                lineToRelative(3.26f, -2.25f)
                curveToRelative(1.16f, -0.8f, 2.74f, 0.03f, 2.74f, 1.44f)
                verticalLineToRelative(8.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.74f, 1.44f)
                close()
                moveTo(12f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(7f, 18f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(18f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _VideoAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoAdd24: ImageVector? = null
