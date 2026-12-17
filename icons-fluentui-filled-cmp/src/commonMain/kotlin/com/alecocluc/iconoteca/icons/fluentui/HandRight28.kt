package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HandRight28: ImageVector
    get() {
        if (_HandRight28 != null) {
            return _HandRight28!!
        }
        _HandRight28 = ImageVector.Builder(
            name = "HandRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 3f)
                verticalLineToRelative(9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(10.25f)
                curveToRelative(0f, 2.52f, 0.98f, 5.3f, 1.64f, 6.89f)
                arcTo(3.06f, 3.06f, 0f, false, false, 10.5f, 26f)
                horizontalLineToRelative(3.6f)
                curveToRelative(1.23f, 0f, 2.36f, -0.7f, 2.9f, -1.81f)
                lineToRelative(0.7f, -1.4f)
                curveToRelative(0.3f, -0.6f, 0.64f, -1.17f, 1.03f, -1.7f)
                lineToRelative(2.8f, -3.78f)
                lineToRelative(2.62f, -1.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.35f, -0.63f)
                curveToRelative(0f, -0.49f, -0.21f, -0.89f, -0.55f, -1.17f)
                curveToRelative(-0.3f, -0.26f, -0.7f, -0.4f, -1.06f, -0.47f)
                arcToRelative(5.58f, 5.58f, 0f, false, false, -2.42f, 0.16f)
                arcToRelative(8.1f, 8.1f, 0f, false, false, -1.97f, 0.84f)
                verticalLineTo(4.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
        }.build()
        return _HandRight28!!
    }

@Suppress("ObjectPropertyName")
private var _HandRight28: ImageVector? = null
