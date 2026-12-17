package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HandRight24: ImageVector
    get() {
        if (_HandRight24 != null) {
            return _HandRight24!!
        }
        _HandRight24 = ImageVector.Builder(
            name = "HandRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4.25f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(8.75f)
                curveToRelative(0f, 2.18f, 1.17f, 4.51f, 1.91f, 5.8f)
                arcTo(3f, 3f, 0f, false, false, 9.54f, 22f)
                horizontalLineToRelative(2.16f)
                curveToRelative(1.24f, 0f, 2.36f, -0.7f, 2.91f, -1.8f)
                lineToRelative(0.14f, -0.26f)
                curveToRelative(0.42f, -0.85f, 0.94f, -1.63f, 1.56f, -2.34f)
                lineToRelative(2.2f, -2.55f)
                lineToRelative(2.2f, -1.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.29f, -0.6f)
                curveToRelative(0f, -0.49f, -0.26f, -0.85f, -0.6f, -1.06f)
                curveToRelative(-0.29f, -0.2f, -0.64f, -0.27f, -0.95f, -0.31f)
                curveToRelative(-0.64f, -0.08f, -1.41f, 0f, -2.1f, 0.13f)
                curveToRelative(-0.5f, 0.1f, -0.97f, 0.3f, -1.35f, 0.5f)
                verticalLineTo(4.26f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(4.25f)
                close()
            }
        }.build()
        return _HandRight24!!
    }

@Suppress("ObjectPropertyName")
private var _HandRight24: ImageVector? = null
