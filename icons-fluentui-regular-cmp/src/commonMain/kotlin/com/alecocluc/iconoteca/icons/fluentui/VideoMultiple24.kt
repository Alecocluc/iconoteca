package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoMultiple24: ImageVector
    get() {
        if (_VideoMultiple24 != null) {
            return _VideoMultiple24!!
        }
        _VideoMultiple24 = ImageVector.Builder(
            name = "VideoMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 8.25f)
                curveTo(4.5f, 6.45f, 5.96f, 5f, 7.75f, 5f)
                horizontalLineToRelative(6f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.23f, 2.9f)
                lineToRelative(2.27f, -1.58f)
                arcTo(1.75f, 1.75f, 0f, false, true, 22f, 7.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.41f, -1.6f, 2.24f, -2.75f, 1.43f)
                lineToRelative(-2.27f, -1.59f)
                arcTo(3.25f, 3.25f, 0f, false, true, 13.75f, 17f)
                horizontalLineToRelative(-6f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.25f, -3.25f)
                verticalLineToRelative(-5.5f)
                close()
                moveTo(17f, 12.28f)
                lineToRelative(3.1f, 2.17f)
                curveToRelative(0.17f, 0.12f, 0.4f, 0f, 0.4f, -0.2f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.2f, -0.23f, -0.32f, -0.4f, -0.2f)
                lineTo(17f, 9.72f)
                verticalLineToRelative(2.56f)
                close()
                moveTo(7.75f, 6.5f)
                curveTo(6.78f, 6.5f, 6f, 7.28f, 6f, 8.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(6f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(3.5f, 8.25f)
                verticalLineToRelative(-0.24f)
                curveTo(2.6f, 8.58f, 2f, 9.6f, 2f, 10.75f)
                verticalLineToRelative(3f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 5.75f, 5.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.15f, 0f, 2.17f, -0.6f, 2.74f, -1.5f)
                horizontalLineTo(7.75f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -4.25f, -4.25f)
                verticalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _VideoMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoMultiple24: ImageVector? = null
