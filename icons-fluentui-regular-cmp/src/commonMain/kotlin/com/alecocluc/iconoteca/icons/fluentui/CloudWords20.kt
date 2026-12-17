package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudWords20: ImageVector
    get() {
        if (_CloudWords20 != null) {
            return _CloudWords20!!
        }
        _CloudWords20 = ImageVector.Builder(
            name = "CloudWords20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(4f, 11.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(7.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(3.15f, -2.75f)
                curveTo(14.4f, 5.92f, 12.82f, 4f, 10f, 4f)
                curveTo(7.18f, 4f, 5.59f, 5.9f, 5.35f, 8.25f)
                horizontalLineTo(5.1f)
                arcTo(3.34f, 3.34f, 0f, false, false, 2f, 11.62f)
                arcTo(3.33f, 3.33f, 0f, false, false, 5.28f, 15f)
                horizontalLineToRelative(9.44f)
                arcTo(3.33f, 3.33f, 0f, false, false, 18f, 11.62f)
                arcToRelative(3.33f, 3.33f, 0f, false, false, -3.28f, -3.37f)
                horizontalLineToRelative(-0.07f)
                close()
                moveToRelative(-8.3f, 0.1f)
                curveTo(6.55f, 6.32f, 7.89f, 5f, 10f, 5f)
                curveToRelative(2.1f, 0f, 3.45f, 1.32f, 3.65f, 3.35f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 0.9f)
                horizontalLineToRelative(0.07f)
                arcTo(2.33f, 2.33f, 0f, false, true, 17f, 11.62f)
                arcTo(2.33f, 2.33f, 0f, false, true, 14.72f, 14f)
                horizontalLineTo(5.28f)
                arcTo(2.33f, 2.33f, 0f, false, true, 3f, 11.62f)
                arcToRelative(2.33f, 2.33f, 0f, false, true, 2.28f, -2.37f)
                horizontalLineToRelative(0.07f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -0.9f)
                close()
            }
        }.build()
        return _CloudWords20!!
    }

@Suppress("ObjectPropertyName")
private var _CloudWords20: ImageVector? = null
