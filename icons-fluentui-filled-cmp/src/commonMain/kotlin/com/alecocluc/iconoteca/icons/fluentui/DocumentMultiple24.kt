package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentMultiple24: ImageVector
    get() {
        if (_DocumentMultiple24 != null) {
            return _DocumentMultiple24!!
        }
        _DocumentMultiple24 = ImageVector.Builder(
            name = "DocumentMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4.25f)
                curveTo(4f, 3.01f, 5f, 2f, 6.25f, 2f)
                horizontalLineToRelative(4.25f)
                verticalLineToRelative(4.75f)
                curveTo(10.5f, 7.99f, 11.51f, 9f, 12.75f, 9f)
                horizontalLineToRelative(4.75f)
                verticalLineToRelative(8.25f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-9f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-13f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.75f)
                verticalLineTo(2.47f)
                lineToRelative(0.22f, 0.19f)
                lineToRelative(4.62f, 4.62f)
                lineToRelative(0.2f, 0.22f)
                horizontalLineToRelative(-4.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 22f)
                curveToRelative(-0.98f, 0f, -1.81f, -0.63f, -2.12f, -1.5f)
                horizontalLineToRelative(8.62f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(8.94f)
                lineToRelative(0.84f, 0.84f)
                curveToRelative(0.42f, 0.42f, 0.66f, 1f, 0.66f, 1.59f)
                verticalLineToRelative(5.88f)
                arcTo(4.75f, 4.75f, 0f, false, true, 15.25f, 22f)
                horizontalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _DocumentMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentMultiple24: ImageVector? = null
