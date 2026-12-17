package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoAdd24: ImageVector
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
                moveTo(5.25f, 4f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(5.56f)
                curveToRelative(0.44f, -0.43f, 0.95f, -0.8f, 1.5f, -1.08f)
                verticalLineTo(7.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.9f, -0.7f, 1.66f, -1.58f, 1.74f)
                arcToRelative(6.56f, 6.56f, 0f, false, true, 0.06f, 1.5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 16f, 14.75f)
                verticalLineToRelative(-0.31f)
                lineToRelative(3.26f, 2.25f)
                curveToRelative(1.16f, 0.8f, 2.74f, -0.03f, 2.74f, -1.44f)
                verticalLineToRelative(-8.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.74f, -1.44f)
                lineTo(16f, 7.56f)
                verticalLineToRelative(-0.31f)
                curveTo(16f, 5.45f, 14.54f, 4f, 12.75f, 4f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(16f, 9.38f)
                lineToRelative(4.11f, -2.83f)
                curveToRelative(0.17f, -0.12f, 0.4f, 0f, 0.4f, 0.2f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineTo(16f, 12.62f)
                verticalLineTo(9.38f)
                close()
                moveToRelative(-4f, 8.12f)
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
