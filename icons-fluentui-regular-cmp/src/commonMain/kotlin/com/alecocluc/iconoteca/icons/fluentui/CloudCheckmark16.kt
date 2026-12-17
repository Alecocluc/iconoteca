package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudCheckmark16: ImageVector
    get() {
        if (_CloudCheckmark16 != null) {
            return _CloudCheckmark16!!
        }
        _CloudCheckmark16 = ImageVector.Builder(
            name = "CloudCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                horizontalLineToRelative(0.77f)
                curveToRelative(0.03f, 0.34f, 0.1f, 0.68f, 0.19f, 1f)
                horizontalLineToRelative(-0.96f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -0.22f, -6.5f)
                arcToRelative(4f, 4f, 0f, false, true, 7.89f, -0.32f)
                curveToRelative(-0.35f, -0.09f, -0.71f, -0.15f, -1.09f, -0.17f)
                arcTo(3f, 3f, 0f, false, false, 8f, 3f)
                close()
                moveToRelative(7f, 7.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(9.5f, 11.29f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _CloudCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _CloudCheckmark16: ImageVector? = null
