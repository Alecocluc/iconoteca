package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CubeQuick16: ImageVector
    get() {
        if (_CubeQuick16 != null) {
            return _CubeQuick16!!
        }
        _CubeQuick16 = ImageVector.Builder(
            name = "CubeQuick16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.07f, 4.14f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.14f, 0f)
                lineTo(7.68f, 5.29f)
                curveTo(7.26f, 5.51f, 7f, 5.94f, 7f, 6.4f)
                verticalLineToRelative(3.2f)
                curveToRelative(0f, 0.46f, 0.26f, 0.9f, 0.68f, 1.1f)
                lineToRelative(2.25f, 1.16f)
                curveToRelative(0.36f, 0.18f, 0.78f, 0.18f, 1.14f, 0f)
                lineToRelative(2.25f, -1.15f)
                curveToRelative(0.42f, -0.22f, 0.68f, -0.65f, 0.68f, -1.12f)
                verticalLineTo(6.4f)
                curveToRelative(0f, -0.46f, -0.26f, -0.9f, -0.68f, -1.1f)
                lineToRelative(-2.25f, -1.16f)
                close()
                moveToRelative(-0.68f, 0.89f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0.22f, 0f)
                lineToRelative(2.25f, 1.15f)
                curveToRelative(0.09f, 0.04f, 0.14f, 0.13f, 0.14f, 0.22f)
                verticalLineToRelative(3.2f)
                curveToRelative(0f, 0.09f, -0.05f, 0.17f, -0.14f, 0.22f)
                lineToRelative(-2.25f, 1.15f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.22f, 0f)
                lineTo(8.14f, 9.82f)
                arcTo(0.25f, 0.25f, 0f, false, true, 8f, 9.59f)
                verticalLineTo(6.4f)
                curveToRelative(0f, -0.09f, 0.05f, -0.18f, 0.14f, -0.22f)
                lineToRelative(2.25f, -1.15f)
                close()
                moveTo(9.22f, 6.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.44f, 0.9f)
                lineToRelative(1.22f, 0.6f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(8.06f)
                lineToRelative(1.22f, -0.61f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.44f, -0.9f)
                lineToRelative(-1.28f, 0.64f)
                lineToRelative(-1.28f, -0.64f)
                close()
                moveTo(1.5f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(0.5f, -2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _CubeQuick16!!
    }

@Suppress("ObjectPropertyName")
private var _CubeQuick16: ImageVector? = null
