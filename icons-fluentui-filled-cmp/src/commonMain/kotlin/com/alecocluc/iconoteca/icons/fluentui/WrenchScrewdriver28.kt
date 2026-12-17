package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WrenchScrewdriver28: ImageVector
    get() {
        if (_WrenchScrewdriver28 != null) {
            return _WrenchScrewdriver28!!
        }
        _WrenchScrewdriver28 = ImageVector.Builder(
            name = "WrenchScrewdriver28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.37f, 2.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.74f, 0f)
                arcTo(6.5f, 6.5f, 0f, false, true, 11f, 14.67f)
                verticalLineTo(24f)
                lineToRelative(-0.01f, 0.2f)
                arcTo(2f, 2f, 0f, false, true, 7f, 24f)
                verticalLineToRelative(-9.32f)
                arcTo(6.5f, 6.5f, 0f, false, true, 5.9f, 2.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.1f, 0.66f)
                verticalLineTo(6.5f)
                lineToRelative(0.01f, 0.2f)
                arcTo(2f, 2f, 0f, false, false, 9f, 8.5f)
                lineToRelative(0.2f, -0.01f)
                arcTo(2f, 2f, 0f, false, false, 11f, 6.5f)
                verticalLineTo(3.45f)
                curveToRelative(0f, -0.27f, 0.14f, -0.51f, 0.37f, -0.65f)
                close()
                moveTo(25f, 22f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineToRelative(-3.5f)
                horizontalLineToRelative(8f)
                verticalLineTo(22f)
                close()
                moveTo(22.18f, 2f)
                curveToRelative(0.23f, 0.04f, 0.44f, 0.18f, 0.56f, 0.39f)
                lineToRelative(1.25f, 2.25f)
                curveToRelative(0.11f, 0.2f, 0.12f, 0.45f, 0.03f, 0.66f)
                lineToRelative(-0.94f, 2.1f)
                verticalLineTo(14f)
                horizontalLineToRelative(1.17f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(17f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-2.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1.33f)
                verticalLineTo(7.4f)
                lineToRelative(-0.93f, -2.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.03f, -0.66f)
                lineToRelative(1.25f, -2.25f)
                lineToRelative(0.05f, -0.09f)
                curveToRelative(0.14f, -0.19f, 0.36f, -0.3f, 0.6f, -0.3f)
                horizontalLineToRelative(2.1f)
                close()
            }
        }.build()
        return _WrenchScrewdriver28!!
    }

@Suppress("ObjectPropertyName")
private var _WrenchScrewdriver28: ImageVector? = null
