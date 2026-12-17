package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudWords28: ImageVector
    get() {
        if (_CloudWords28 != null) {
            return _CloudWords28!!
        }
        _CloudWords28 = ImageVector.Builder(
            name = "CloudWords28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 11.78f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                curveToRelative(0.01f, 0.4f, 0.34f, 0.72f, 0.75f, 0.72f)
                horizontalLineToRelative(0.25f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineToRelative(-13f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(0.25f)
                curveToRelative(0.4f, 0f, 0.74f, -0.32f, 0.75f, -0.72f)
                close()
                moveTo(14f, 5f)
                arcToRelative(7f, 7f, 0f, false, false, -6.93f, 6.02f)
                arcTo(5.5f, 5.5f, 0f, false, false, 7.5f, 22f)
                horizontalLineToRelative(13f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0.43f, -10.98f)
                arcTo(7f, 7f, 0f, false, false, 14f, 5f)
                close()
                moveToRelative(-2.25f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(6f, 16.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(9.75f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _CloudWords28!!
    }

@Suppress("ObjectPropertyName")
private var _CloudWords28: ImageVector? = null
